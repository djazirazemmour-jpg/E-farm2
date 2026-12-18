# Analyse du besoin – E-Farm

**Auteurs :** 
Khiter Fatima Zahra - Groupe 5
Zemmour Djazira – Groupe 4

**Matière :** Programmation orientée objet (Java)

## 1. Description du besoin

E-Farm est une application console en Java qui relie une **ferme** à une **boutique en ligne**.
Le gestionnaire ajoute des cultures et des élevages, récolte les produits, puis les met dans un catalogue.
Un client peut ensuite commander ces produits avec son solde.

## 2. Acteurs

| Acteur | Rôle |
|---|---|
| Gestionnaire de la ferme | Ajoute les productions, affiche la ferme, récolte les produits |
| Client | Consulte le catalogue, passe une commande, consulte son solde |

## 3. Fonctionnalités principales

1. Ajouter une agriculture (nom, quantité, prix, surface)
2. Ajouter un élevage (nom, quantité, prix, nombre d'animaux)
3. Afficher la ferme
4. Récolter les produits (ils vont dans le catalogue)
5. Afficher le catalogue
6. Passer une commande
7. Afficher le solde du client

## 4. Règles de gestion

- La quantité, le prix, la surface et le nombre d'animaux doivent être **positifs**.
- On ne peut commander qu'un produit **qui existe** dans le catalogue.
- La quantité commandée doit être **supérieure à 0**.
- Si le stock est insuffisant, la commande est refusée (`StockInsuffisantException`).
- Le total de la commande est débité du solde du client.

## 5. Classes principales

| Package | Classes | Rôle |
|---|---|---|
| `ferme` | `Production` (abstraite), `Agriculture`, `Elevage`, `Recoltable` (interface), `Ferme` | Gérer les productions et la récolte |
| `ecommerce` | `Produit`, `Catalogue`, `Client`, `Commande`, `StockInsuffisantException` | Vendre les produits récoltés |
| (racine) | `Main` | Menu et démonstration |
