package ferme;

import ecommerce.Produit;

public class Elevage extends Production implements Recoltable {

    private int nbAnimaux;

    public Elevage(String nom, double quantite, double prixUnitaire, int nbAnimaux) {
        super(nom, quantite, prixUnitaire);
        setNbAnimaux(nbAnimaux);
    }

    public int getNbAnimaux() { return nbAnimaux; }

    public void setNbAnimaux(int nbAnimaux) {
        if (nbAnimaux <= 0) {
            throw new IllegalArgumentException("Le nombre d'animaux doit etre positif.");
        }
        this.nbAnimaux = nbAnimaux;
    }

    @Override
    public double calculerRendement() {
        return quantite / nbAnimaux;
    }

    @Override
    public Produit recolter() {
        return new Produit(nom, prixUnitaire, (int) quantite);
    }

    @Override
    public String toString() {
        return "Elevage : " + super.toString() + ", animaux: " + nbAnimaux;
    }
}
