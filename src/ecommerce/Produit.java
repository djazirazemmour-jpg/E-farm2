package ecommerce;

public class Produit {

    public static final double TVA = 0.09;

    private String nom;
    private double prix;
    private int stock;

    public Produit() {
        this("Sans nom", 1, 0);
    }

    public Produit(String nom, double prix) {
        this(nom, prix, 0);
    }

    public Produit(String nom, double prix, int stock) {
        setNom(nom);
        setPrix(prix);
        setStock(stock);
    }

    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    public int getStock() {
        return stock;
    }

    public void setPrix(double prix) {
        if (prix <= 0) {
            throw new IllegalArgumentException("Le prix doit etre superieur a 0.");
        }
        this.prix = prix;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Le stock ne peut pas etre negatif.");
        }
        this.stock = stock;
    }

    public double prixTTC(int quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException(
                    "La quantite doit etre superieure a 0.");
        }
        return prix * quantite * (1 + TVA);
    }

    @Override
    public String toString() {
        return nom + " - " + prix + " DA (stock: " + stock + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Produit))
            return false;
        return nom.equalsIgnoreCase(((Produit) o).nom);
    }

    @Override
    public int hashCode() {
        return nom.toLowerCase().hashCode();
    }

    public void setNom(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le nom du produit ne peut pas etre vide.");
        }
        this.nom = nom.trim();
    }
}
