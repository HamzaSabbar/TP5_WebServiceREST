from pathlib import Path
import pickle

from fastapi import FastAPI, HTTPException
from pydantic import BaseModel


MODEL_PATH = Path(__file__).resolve().parent / "model.pkl"


app = FastAPI(
    title="E-Commerce API",
    description="API REST pour gerer des produits, calculer des KPI et predire la demande",
    version="1.0.0",
)


class Item(BaseModel):
    name: str
    price: float
    in_stock: bool = True
    sales: int
    views: int


db: list[Item] = []


try:
    with MODEL_PATH.open("rb") as file:
        model = pickle.load(file)
    print("Modele ML charge avec succes !")
except FileNotFoundError:
    print("ATTENTION : model.pkl introuvable. Lancez training.py d'abord !")
    model = None


@app.get("/")
def read_root():
    return {"message": "Hello World - E-Commerce API"}


@app.post("/items/")
def create_item(item: Item):
    db.append(item)
    return {
        "message": "Item cree avec succes",
        "id": len(db) - 1,
        "item": item,
    }


@app.get("/items/{item_id}")
def read_item(item_id: int):
    if item_id < 0 or item_id >= len(db):
        raise HTTPException(status_code=404, detail="Produit introuvable")
    item = db[item_id]
    return {
        "id": item_id,
        "name": item.name,
        "price": item.price,
        "in_stock": item.in_stock,
        "sales": item.sales,
        "views": item.views,
    }


@app.get("/items/")
def list_items():
    return {"items": db, "count": len(db)}


@app.put("/items/{item_id}")
def update_item(item_id: int, item: Item):
    if item_id < 0 or item_id >= len(db):
        raise HTTPException(status_code=404, detail="Produit introuvable")
    db[item_id] = item
    return {"message": "Produit mis a jour", "id": item_id, "item": item}


@app.delete("/items/{item_id}")
def delete_item(item_id: int):
    if item_id < 0 or item_id >= len(db):
        raise HTTPException(status_code=404, detail="Produit introuvable")
    deleted = db.pop(item_id)
    return {"message": "Produit supprime", "item": deleted}


@app.get("/kpi/total_products")
def total_products():
    return {"total": len(db)}


@app.get("/kpi/total_value")
def total_value():
    total = sum(item.price for item in db)
    return {"total_value": round(total, 2)}


@app.get("/kpi/in_stock")
def in_stock_products():
    count = sum(1 for item in db if item.in_stock)
    return {"in_stock": count}


@app.get("/kpi/best_seller")
def best_seller():
    if not db:
        raise HTTPException(status_code=404, detail="Aucun produit")
    best = max(db, key=lambda item: item.sales)
    return {"best_seller": best.name, "sales": best.sales}


@app.get("/kpi/average_price")
def average_price():
    if not db:
        return {"average_price": 0}
    avg = sum(item.price for item in db) / len(db)
    return {"average_price": round(avg, 2)}


@app.get("/kpi/conversion_rate")
def conversion_rate():
    if not db:
        return {"conversion_rate": 0}

    rates = []
    for item in db:
        if item.views > 0:
            rates.append(item.sales / item.views)

    avg_rate = sum(rates) / len(rates) if rates else 0
    return {"conversion_rate": round(avg_rate * 100, 2)}


@app.post("/predict")
def predict(item: Item):
    if model is None:
        raise HTTPException(
            status_code=500,
            detail="Modele ML non disponible. Lancez training.py d'abord !",
        )

    features = [[item.price, item.sales, item.views]]
    prediction = model.predict(features)[0]
    return {
        "product": item.name,
        "prediction": prediction,
        "message": f"Le produit '{item.name}' est classe : {prediction} Demand",
    }
