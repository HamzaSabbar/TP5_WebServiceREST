from pathlib import Path
import pickle
from typing import Optional

from fastapi import FastAPI, HTTPException
from pydantic import BaseModel


MODEL_PATH = Path(__file__).resolve().parent / "banque_model.pkl"


app = FastAPI(
    title="Banque API",
    description="API REST pour analyser les clients et predire le risque de credit",
    version="1.0.0",
)


class Client(BaseModel):
    id: Optional[int] = None
    nom: str
    revenu: float
    age: int
    ratio_dette: float
    retards_paiement: int
    credit_utilise: float


clients_db: list[Client] = []


try:
    with MODEL_PATH.open("rb") as file:
        model = pickle.load(file)
    print("Modele banque charge !")
except FileNotFoundError:
    model = None
    print("ATTENTION : banque_model.pkl introuvable !")


@app.get("/")
def root():
    return {"message": "Banque API - Analyse de credit"}


@app.post("/clients/")
def create_client(client: Client):
    client.id = len(clients_db)
    clients_db.append(client)
    return {"message": "Client ajoute", "id": client.id, "client": client}


@app.get("/clients/{client_id}")
def get_client(client_id: int):
    if client_id < 0 or client_id >= len(clients_db):
        raise HTTPException(status_code=404, detail="Client introuvable")
    return clients_db[client_id]


@app.get("/clients/")
def list_clients():
    return {"clients": clients_db, "total": len(clients_db)}


@app.put("/clients/{client_id}")
def update_client(client_id: int, client: Client):
    if client_id < 0 or client_id >= len(clients_db):
        raise HTTPException(status_code=404, detail="Client introuvable")
    client.id = client_id
    clients_db[client_id] = client
    return {"message": "Client mis a jour", "client": client}


@app.delete("/clients/{client_id}")
def delete_client(client_id: int):
    if client_id < 0 or client_id >= len(clients_db):
        raise HTTPException(status_code=404, detail="Client introuvable")
    deleted = clients_db.pop(client_id)
    return {"message": "Client supprime", "client": deleted}


@app.get("/kpi/total_clients")
def total_clients():
    return {"total": len(clients_db)}


@app.get("/kpi/revenu_moyen")
def revenu_moyen():
    if not clients_db:
        return {"revenu_moyen": 0}
    avg = sum(c.revenu for c in clients_db) / len(clients_db)
    return {"revenu_moyen": round(avg, 2)}


@app.get("/kpi/taux_defaut")
def taux_defaut():
    if not clients_db:
        return {"taux_defaut": 0}
    a_risque = sum(1 for c in clients_db if c.retards_paiement > 2)
    taux = a_risque / len(clients_db) * 100
    return {"taux_defaut": round(taux, 2)}


@app.get("/kpi/clients_a_risque")
def clients_a_risque():
    risque = [
        c for c in clients_db if c.retards_paiement > 2 or c.ratio_dette > 0.5
    ]
    return {"clients_a_risque": len(risque), "clients": risque}


@app.post("/predict")
def predict_credit(client: Client):
    if model is None:
        raise HTTPException(status_code=500, detail="Modele non disponible")

    features = [[
        client.revenu,
        client.age,
        client.ratio_dette,
        client.retards_paiement,
        client.credit_utilise,
    ]]

    prediction = model.predict(features)[0]
    return {
        "client": client.nom,
        "decision": prediction,
        "message": f"Decision pour {client.nom} : {prediction}",
    }
