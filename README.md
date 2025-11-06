# Tests automatisés — Katalon Studio

Automatisation des scénarios de test pour le site de démonstration Sauce Demo.

Tool: **Katalon Studio** (tested with v10.4.0)

## Aperçu

Ce dépôt contient des cas de tests automatisés pour https://www.saucedemo.com. Les scénarios couvrent la connexion, le parcours produit (ajout au panier) et le processus de checkout.

## Site de test et comptes

URL: `https://www.saucedemo.com`

Exemple de compte de test (fourni par le site) :

```
Username: standard_user
Password: secret_sauce
```

## Prérequis

- Katalon Studio (version recommandée : 10.x)
- Git configuré sur votre machine
- (Optionnel) JDK compatible si votre Katalon nécessite Java

## Installation & préparation

1. Installer Katalon Studio (édition gratuite suffit).
2. Configurer Git et cloner ce dépôt.
3. Ouvrir le projet dans Katalon Studio (Import -> Local Project).
4. Créer une branche pour vos modifications (par ex. `feature/xxx`).

## Structure du projet (notable)

- `Object Repository/` — éléments d'interface (Login, ParcoursProduit, Checkout, etc.)
- `Test Cases/` — cas de test (Login_Automation, Parcours_Produit, Checkout_process...)
- `Test Suites/` — suites de tests (ex : `Shipping_Test Suite`)
- `Scripts/`, `Keywords/`, `Libs/` — scripts et mots-clés personnalisés

## Object repositories capturés

- `Object Repository/Login`
- `Object Repository/ParcoursProduit`
- `Object Repository/Checkout`
- `Object Repository/MessagedeValidation`

## Cas de tests (scénarios)

1. Login
	- Vérifier qu'un utilisateur valide (`standard_user`) peut se connecter.
	- Vérifier qu'un utilisateur bloqué ne peut pas se connecter.

2. Parcours produit
	- Ajouter un produit au panier.
	- Vérifier que le produit apparaît dans le panier.

3. Checkout
	- Compléter le checkout avec des informations valides (prénom, nom, code postal).
	- Vérifier que la commande est confirmée et que le message de succès apparaît.

## Test suite recommandée

Une suite combinant : `Login` + `Parcours produit` + `Checkout`.

## Exécution des tests

- Ouvrir Katalon Studio, sélectionner la `Test Suite` souhaitée et lancer l'exécution.
- Pour intégration CI/CD, exporter le projet ou utiliser la ligne de commande Katalon (selon votre licence et configuration).
