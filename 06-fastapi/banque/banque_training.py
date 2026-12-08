from pathlib import Path
import pickle
import random

from sklearn.ensemble import RandomForestClassifier
from sklearn.metrics import accuracy_score
from sklearn.model_selection import train_test_split


BASE_DIR = Path(__file__).resolve().parent
MODEL_PATH = BASE_DIR / "banque_model.pkl"


random.seed(42)


def generer_client():
    revenu = random.randint(10000, 200000)
    age = random.randint(18, 80)
    dette = random.uniform(0, 1)
    retards = random.randint(0, 10)
    credit = random.randint(0, 500000)

    if retards > 5 or dette > 0.8:
        label = "Refuse"
    elif retards > 2 or dette > 0.5:
        label = "Risque"
    else:
        label = "Accepte"

    return [revenu, age, dette, retards, credit], label


data = [generer_client() for _ in range(200)]
X = [d[0] for d in data]
y = [d[1] for d in data]

X_train, X_test, y_train, y_test = train_test_split(
    X, y, test_size=0.2, random_state=42
)

model = RandomForestClassifier(n_estimators=100, random_state=42)
model.fit(X_train, y_train)

y_pred = model.predict(X_test)
print(f"Precision du modele : {accuracy_score(y_test, y_pred) * 100:.2f}%")

with MODEL_PATH.open("wb") as file:
    pickle.dump(model, file)

print(f"Modele banque sauvegarde dans {MODEL_PATH.name} !")
