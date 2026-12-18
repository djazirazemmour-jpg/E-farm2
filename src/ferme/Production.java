package ferme;
public abstract class Production {

    private static int nbProductions = 0;

    protected String nom;
    protected double quantite;
    protected double prixUnitaire;

    public Production(String nom, double quantite, double prixUnitaire) {
        setNom(nom);
        setQuantite(quantite);
        setPrixUnitaire(prixUnitaire);
        nbProductions++;
    }

    public abstract double calculerRendement();

    public String getNom() { return nom; }
    public double getQuantite() { return quantite; }
    public double getPrixUnitaire() { return prixUnitaire; }

    public void setNom(String nom) {
        if (nom == null || nom.equals("")) {
            throw new IllegalArgumentException("Le nom ne peut pas etre vide.");
        }
        for (int i = 0; i < nom.length(); i++) {
            char c = nom.charAt(i);
            if (c >= '0' && c <= '9') {
                throw new IllegalArgumentException("Le nom ne doit pas contenir de chiffres.");
            }
        }
        this.nom = nom;
    }

    public void setQuantite(double quantite) {
        if (quantite < 0) {
            throw new IllegalArgumentException("La quantite ne peut pas etre negative.");
        }
        this.quantite = quantite;
    }

    public void setPrixUnitaire(double prixUnitaire) {
        if (prixUnitaire < 0) {
            throw new IllegalArgumentException("Le prix ne peut pas etre negatif.");
        }
        this.prixUnitaire = prixUnitaire;
    }

    public static int getNbProductions() {
        return nbProductions;
    }

    @Override
    public String toString() {
        return nom + " (quantite: " + quantite + ")";
    }
}