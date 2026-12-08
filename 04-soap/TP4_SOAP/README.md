# TP4 - Web Service SOAP

## Objectifs
- Comprendre l'architecture d'un Web Service SOAP
- Implémenter un Web Service SOAP avec JAX-WS
- Publier un service SOAP
- Générer et consommer un client SOAP
- Tester le service avec SoapUI/Postman

## Partie 1 — Calculatrice à distance

### Q1 — Étapes pour mettre en place un service web SOAP

1. **Définir l'interface** : créer une interface Java annotée @WebService
   et @WebMethod qui expose les méthodes disponibles à distance.

2. **Implémenter le service** : créer une classe qui implémente l'interface
   et annoter avec @WebService(endpointInterface = "...").

3. **Publier le service** : utiliser Endpoint.publish(url, implementation)
   pour démarrer le service sur une URL donnée.

4. **Accéder au WSDL** : le WSDL est généré automatiquement par JAX-WS
   et accessible via url?wsdl.

5. **Générer le client** : utiliser wsimport ou Maven pour générer
   automatiquement les classes proxy côté client depuis le WSDL.

6. **Consommer le service** : le client utilise les classes générées
   pour appeler les méthodes distantes comme si elles étaient locales.

---

### Q2 — Style RPC SOAP

Le style RPC (Remote Procedure Call) SOAP signifie que :
- Chaque appel SOAP correspond à un appel de méthode distante
- Les paramètres sont encapsulés dans une enveloppe SOAP XML
- Le client envoie le nom de la méthode + les paramètres
- Le serveur retourne le résultat dans une réponse SOAP XML

Exemple d'enveloppe SOAP RPC :
<soapenv:Envelope>
    <soapenv:Body>
        <ws:add>
            <nbr1>50</nbr1>
            <nbr2>40</nbr2>
        </ws:add>
    </soapenv:Body>
</soapenv:Envelope>

---

### Q5 — Soustraction et Division

Les méthodes ajoutées dans ICalculatrice.java :

@WebMethod
double subtract(@WebParam(name = "nbr1") double x,
                @WebParam(name = "nbr2") double y);

@WebMethod
double divide(@WebParam(name = "nbr1") double x,
              @WebParam(name = "nbr2") double y) throws ArithmeticException;

Gestion de l'exception dans CalculatriceImp.java :

@Override
public double divide(double x, double y) throws ArithmeticException {
    if (y == 0) {
        throw new ArithmeticException("Division par zéro impossible !");
    }
    return x / y;
}

---

### Q10 — Tableau WSDL

| Élément WSDL         | Nom trouvé                      | Rôle                                              |
|----------------------|---------------------------------|---------------------------------------------------|
| portType             | ICalculatrice                   | Contrat des opérations : liste toutes les méthodes|
| binding              | CalculatriceImpPortBinding      | Définit le protocole SOAP et l'encodage utilisé   |
| service              | CalculatriceImpService          | URL de déploiement du service                     |
| message              | add, addResponse...             | Structure des paramètres d'entrée et de sortie    |
| types                | schema                          | Schéma XML des types de données échangés          |

---

## Partie 2 — Test avec SoapUI

### Étapes de test
1. Installer SoapUI depuis https://www.soapui.org
2. Créer un nouveau projet SOAP
3. Renseigner le nom du projet : CalculatriceSOAP
4. Renseigner l'URL du WSDL : http://localhost:9000/calculatrice?wsdl
5. SoapUI génère automatiquement les requêtes pour chaque méthode
6. Tester les opérations :

Test addition :
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ws="http://ws.example.org/">
    <soapenv:Body>
        <ws:add>
            <nbr1>50</nbr1>
            <nbr2>40</nbr2>
        </ws:add>
    </soapenv:Body>
</soapenv:Envelope>

Réponse attendue :
<S:Envelope>
    <S:Body>
        <ns2:addResponse>
            <return>90.0</return>
        </ns2:addResponse>
    </S:Body>
</S:Envelope>

---

## Partie 3 — Client Java

### Q2 — Outil de génération du client

L'outil Java qui génère automatiquement les classes client à partir
du WSDL est wsimport.

Il génère :
- Le proxy SOAP : classe qui envoie les requêtes SOAP au serveur
- Les types JAXB : classes Java correspondant aux types XML du WSDL
- La classe service : point d'entrée pour créer le proxy

Méthode 1 — Commande wsimport :
wsimport -keep -s src/main/java http://localhost:9000/calculatrice?wsdl

Méthode 2 — Maven :
mvn clean generate-sources

---

## Architecture SOAP

CLIENT                              SERVEUR
──────────────────────────          ──────────────────────────
1. Crée CalculatriceService         1. Publie le service
2. Récupère le port (proxy)         2. WSDL disponible sur ?wsdl
3. Appelle port.add(50, 40)
        ──── requête SOAP XML ────>
        <──── réponse SOAP XML ────
4. Reçoit résultat : 90.0

---

## Différence RMI vs SOAP

| Critère          | RMI              | SOAP                  |
|------------------|------------------|-----------------------|
| Protocole        | Java RMI         | HTTP + XML            |
| Langage          | Java uniquement  | Tout langage          |
| Format           | Binaire Java     | XML                   |
| Interopérabilité | Java only        | Multi-langage         |
| Complexité       | Simple           | Plus verbeux          |
| Usage            | Apps Java intern | Services web publics  |

---

## Étude de cas II — Banque à distance

### Services exposés

| Méthode                  | Description                        |
|--------------------------|------------------------------------|
| consulterSolde(id)       | Retourne le solde d'un compte      |
| retirer(id, montant)     | Retire un montant du compte        |
| deposer(id, montant)     | Dépose un montant sur le compte    |
| getCompte(id)            | Retourne l'objet Compte complet    |

### Note sur @XmlTransient

La date de création du compte est annotée @XmlTransient pour
l'ignorer lors de la sérialisation Java vers XML :

@XmlTransient
private Date dateCreation;

Sans cette annotation, JAX-WS essaierait de sérialiser la date
en XML, ce qui peut causer des problèmes de compatibilité.

---

## Étude de cas III — ElectroShop

### Services exposés

| Méthode                              | Description                          |
|--------------------------------------|--------------------------------------|
| ajouterVente(...)                    | Enregistre une nouvelle vente        |
| consulterCA(magasin, debut, fin)     | Calcule le CA d'un magasin           |
| topProduits(magasin, debut, fin, n)  | Top N produits vendus                |
| predireVentes(magasin, jour)         | Prédit les ventes par régression     |

### Algorithme de prédiction — Régression Linéaire

La prédiction utilise une régression linéaire simple sur
les 5 derniers jours de ventes :

Formule :
y = a*x + b

où :
a = (n*SUM(XY) - SUM(X)*SUM(Y)) / (n*SUM(X²) - (SUM(X))²)
b = (SUM(Y) - a*SUM(X)) / n

x = numéro du jour (1, 2, 3, 4, 5)
y = montant des ventes ce jour
prediction = a*(n+1) + b

---

## Structure du projet

TP4_SOAP/
├── calculatrice-soap/
│   ├── pom.xml
│   └── src/main/java/org/example/ws/
│       ├── ICalculatrice.java
│       ├── CalculatriceImp.java
│       └── ServeurSOAP.java
├── calculatrice-client/
│   ├── pom.xml
│   └── src/main/java/org/example/
│       └── Main.java
├── banque-soap/
│   ├── pom.xml
│   └── src/main/java/org/example/ws/
│       ├── Compte.java
│       ├── IBanque.java
│       ├── BanqueImp.java
│       └── ServeurBanque.java
├── banque-client/
│   ├── pom.xml
│   └── src/main/java/org/example/
│       └── MainBanque.java
├── electroshop-soap/
│   ├── pom.xml
│   └── src/main/java/org/example/ws/
│       ├── Vente.java
│       ├── IElectroShop.java
│       ├── ElectroShopImp.java
│       └── ServeurElectroShop.java
├── electroshop-client/
│   ├── pom.xml
│   └── src/main/java/org/example/
│       └── MainElectroShop.java
└── README.md

---

## Technologies utilisées

| Technologie | Rôle                                  |
|-------------|---------------------------------------|
| JAX-WS      | Framework Java pour SOAP              |
| Maven       | Gestion des dépendances               |
| wsimport    | Génération du client depuis WSDL      |
| SoapUI      | Test des services SOAP                |
| JAXB        | Sérialisation Java vers XML           |