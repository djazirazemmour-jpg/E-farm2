
package ecommerce;

import java.util.HashMap;

public class Catalogue {

    private HashMap<String, Produit> produits = new HashMap<>();

    public void ajouter(Produit p) {
        if (p == null) {
            throw new IllegalArgumentException(
                "Le produit ne peut pas etre null."
            );
        }

        String nom = p.getNom().trim().toLowerCase();

        if (produits.containsKey(nom)) {
            Produit existant = produits.get(nom);
            existant.setStock(existant.getStock() + p.getStock());
        } else {
            produits.put(nom, p);
        }
    }

    // Retourne null si le produit n'existe pas
    public Produit chercher(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            return null;
        }

        return produits.get(nom.trim().toLowerCase());
    }

    public void afficher() {
        System.out.println("Catalogue :");

        for (Produit p : produits.values()) {
            System.out.println("  - " + p);
        }
    }
}
