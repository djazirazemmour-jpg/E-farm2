package ferme;

import ecommerce.Produit;

// Une agriculture : hérite de Production
public class Agriculture extends Production implements Recoltable {

    private double surface; // en hectares

    public Agriculture(String nom, double quantite, double prixUnitaire, double surface) {
        super(nom, quantite, prixUnitaire);
        this.surface = surface;
    }

    @Override
    public double calculerRendement() {
        return quantite / surface; // kg par hectare
    }

    @Override
    public Produit recolter() {
        return new Produit(nom, prixUnitaire, (int) quantite);
    }

    @Override
    public String toString() {
        return "Agriculture : " + super.toString() + ", surface: " + surface + " ha";
    }
}

