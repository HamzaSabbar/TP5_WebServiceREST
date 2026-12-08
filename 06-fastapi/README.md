# TP6 - Web Service FastAPI

Projet contenant deux APIs FastAPI :

- une API e-commerce avec CRUD, KPI et prediction de demande
- une API banque avec CRUD, KPI et prediction de risque credit

## Structure

```text
TP6_FastAPI/
├── venv/                    # environnement virtuel (ne pas pusher)
├── requirements.txt
├── training.py              # entrainement du modele ML e-commerce
├── model.pkl                # modele sauvegarde (genere par training.py)
├── main.py                  # application FastAPI principale
├── banque/
│   ├── __init__.py
│   ├── banque_main.py       # API banque
│   ├── banque_training.py   # entrainement modele banque
│   └── banque_model.pkl     # modele banque
└── README.md
```

## Installation

### 1. Creer l'environnement virtuel

```bash
python -m venv venv
```

Windows :

```bash
venv\Scripts\activate
```

Mac/Linux :

```bash
source venv/bin/activate
```

### 2. Installer les dependances

```bash
pip install -r requirements.txt
```

### 3. Entrainer les modeles

```bash
python training.py
python banque/banque_training.py
```

### 4. Lancer les APIs

API e-commerce :

```bash
uvicorn main:app --reload --port 8000
```

API banque :

```bash
uvicorn banque.banque_main:app --reload --port 8001
```

### 5. Tester avec Swagger

- http://127.0.0.1:8000/docs
- http://127.0.0.1:8001/docs

## Endpoints principaux

### API e-commerce

- `GET /`
- `POST /items/`
- `GET /items/`
- `GET /items/{item_id}`
- `PUT /items/{item_id}`
- `DELETE /items/{item_id}`
- `GET /kpi/total_products`
- `GET /kpi/total_value`
- `GET /kpi/in_stock`
- `GET /kpi/best_seller`
- `GET /kpi/average_price`
- `GET /kpi/conversion_rate`
- `POST /predict`

### API banque

- `GET /`
- `POST /clients/`
- `GET /clients/`
- `GET /clients/{client_id}`
- `PUT /clients/{client_id}`
- `DELETE /clients/{client_id}`
- `GET /kpi/total_clients`
- `GET /kpi/revenu_moyen`
- `GET /kpi/taux_defaut`
- `GET /kpi/clients_a_risque`
- `POST /predict`

## Remarques

- Les donnees CRUD sont stockees en memoire : elles sont perdues au redemarrage.
- Les chemins des fichiers `.pkl` sont resolus a partir des fichiers Python pour eviter les erreurs de lancement depuis la racine du projet.
