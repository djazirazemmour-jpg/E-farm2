package ferme;


public abstract class Production {

    private static int nbProductions = 0; 

    protected String nom;
    protected double quantite;
    protected double prixUnitaire;

    public Production(String nom, double quantite, double prixUnitaire) {
        this.nom = nom;
        setQuantite(quantite);
        this.prixUnitaire = prixUnitaire;
        nbProductions++;
    }

    
    public abstract double calculerRendement();

    public String getNom() { return nom; }
    public double getQuantite() { return quantite; }

    public void setQuantite(double quantite) {
        if (quantite < 0) {
            throw new IllegalArgumentException("La quantite ne peut pas etre negative.");
        }
        this.quantite = quantite;
    }

    public static int getNbProductions() {
        return nbProductions;
    }

    @Override
    public String toString() {
        return nom + " (quantite: " + quantite + ")";
    }
}

