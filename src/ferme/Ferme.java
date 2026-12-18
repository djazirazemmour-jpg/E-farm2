package ferme;

import ecommerce.Produit;
import java.util.ArrayList;


public class Ferme {

    private String nom;
    private ArrayList<Production> productions = new ArrayList<>();

    public Ferme(String nom) {
        this.nom = nom;
    }

    public void ajouter(Production p) {
        productions.add(p);
    }

    
    public void afficher() {
        System.out.println("Ferme " + nom + " :");
        for (Production p : productions) {
            System.out.println("  - " + p + " | rendement: " + String.format("%.2f", p.calculerRendement()));
        }
    }

    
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



