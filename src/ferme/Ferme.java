package ferme;

import ecommerce.Produit;
import java.util.ArrayList;

// La ferme contient des productions (composition)
public class Ferme {

    private String nom;
    private ArrayList<Production> productions = new ArrayList<>();

    public Ferme(String nom) {
        this.nom = nom;
    }

    public void ajouter(Production p) {
        productions.add(p);
    }

    // Polymorphisme : la liste contient des Culture et des Elevage
    public void afficher() {
        System.out.println("Ferme " + nom + " :");
        for (Production p : productions) {
            System.out.println("  - " + p + " | rendement: " + String.format("%.2f", p.calculerRendement()));
        }
    }

    // LE LIEN ferme -> boutique : on recolte tout et on obtient des produits
    public ArrayList<Produit> recolterTout() {
        ArrayList<Produit> produits = new ArrayList<>();
        for (Production p : productions) {
            if (p instanceof Recoltable) {
                produits.add(((Recoltable) p).recolter());
            }
        }
        return produits;
    }
}



