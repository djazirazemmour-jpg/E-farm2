package ferme;

import ecommerce.Produit;

public class Agriculture extends Production implements Recoltable {

    private double surface;

    public Agriculture(String nom, double quantite, double prixUnitaire, double surface) {
        super(nom, quantite, prixUnitaire);
        setSurface(surface);
    }

    public double getSurface() { return surface; }

    public void setSurface(double surface) {
        if (surface <= 0) {
            throw new IllegalArgumentException("La surface doit etre positive.");
        }
        this.surface = surface;
    }

    @Override
    public double calculerRendement() {
        return quantite / surface;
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
