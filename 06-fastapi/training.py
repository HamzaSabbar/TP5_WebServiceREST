from pathlib import Path
import pickle

from sklearn.tree import DecisionTreeClassifier


BASE_DIR = Path(__file__).resolve().parent
MODEL_PATH = BASE_DIR / "model.pkl"


# Dataset historique BI
data = [
    {"price": 50, "in_stock": 1, "sales": 200, "views": 1000, "label": "High"},
    {"price": 1200, "in_stock": 1, "sales": 20, "views": 200, "label": "Low"},
    {"price": 300, "in_stock": 1, "sales": 80, "views": 500, "label": "Medium"},
    {"price": 20, "in_stock": 1, "sales": 300, "views": 1500, "label": "High"},
    {"price": 800, "in_stock": 0, "sales": 10, "views": 100, "label": "Low"},
    {"price": 150, "in_stock": 1, "sales": 120, "views": 700, "label": "Medium"},
    {"price": 30, "in_stock": 1, "sales": 250, "views": 1200, "label": "High"},
    {"price": 2000, "in_stock": 1, "sales": 5, "views": 50, "label": "Low"},
]

# Preparer X (features) et y (labels)
X = [[d["price"], d["sales"], d["views"]] for d in data]
y = [d["label"] for d in data]

# Entrainer le modele
model = DecisionTreeClassifier(random_state=42)
model.fit(X, y)

# Sauvegarder le modele
with MODEL_PATH.open("wb") as file:
    pickle.dump(model, file)

print(f"Modele entraine et sauvegarde dans {MODEL_PATH.name} !")
print("Classes :", model.classes_)
