package ferme;

import ecommerce.Produit;
import java.util.ArrayList;

public class Ferme {

    private String nom;
    private ArrayList<Production> productions = new ArrayList<>();

    public Ferme(String nom) {
        setNom(nom);
    }

    public String getNom() { return nom; }

    public void setNom(String nom) {
        if (nom == null || nom.equals("")) {
            throw new IllegalArgumentException("Le nom de la ferme ne peut pas etre vide.");
        }
        for (int i = 0; i < nom.length(); i++) {
            char c = nom.charAt(i);
            if (c >= '0' && c <= '9') {
                throw new IllegalArgumentException("Le nom de la ferme ne doit pas contenir de chiffres.");
            }
        }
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