Création de test cases automatisés selon des scénarios bien définis.
Tool : Katalon Studio Version 10.4.0

Site à tester: https://www.saucedemo.com 
-Username : standard_user
-Password : secret_sauce

Instructions :
-Installation de Katalon Studio app free version
-Activation et Configuration du Git
-Clonage du projet
-Import du lien du repository dans Katalon Studio
-Création de la branche : 

Capture des object repositories :
-Object Repository/Login
-Object Repository/ParcoursProduit
-Object Repository/Checkout
-Object Repository/MessagedeValidation

Création de test cases :
1.⁠ ⁠Login
Vérifier qu’un utilisateur valide peut se connecter (user standard).
Vérifier qu’un utilisateur bloqué ne peut pas se connecter.
2.⁠ ⁠Parcours produit
Ajouter un produit au panier.
Vérifier que le produit apparaît bien dans le panier.
3.⁠ Checkout*
Compléter le checkout avec des informations valides.
Vérifier que la commande est confirmée avec le message de succès.

Création de test suite
Login + Parcours produit + Checkout
