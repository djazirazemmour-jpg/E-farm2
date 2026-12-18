package ecommerce;

import java.util.HashMap;

// Le catalogue contient des produits (composition)
public class Catalogue {

    private HashMap<String, Produit> produits = new HashMap<>();

    public void ajouter(Produit p) {
        produits.put(p.getNom().toLowerCase(), p);
    }

    // Retourne null si le produit n'existe pas
    public Produit chercher(String nom) {
        return produits.get(nom.toLowerCase());
    }

    public void afficher() {
        System.out.println("Catalogue :");
        for (Produit p : produits.values()) {
            System.out.println("  - " + p);
        }
    }
}