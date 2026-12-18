package ecommerce;

// Un produit vendu dans la boutique
public class Produit {

    public static final double TVA = 0.09; // constante (final) : 9 %

    private String nom;
    private double prix;
    private int stock;

    // Constructeur par defaut
    public Produit() {
        this("Sans nom", 1, 0);
    }

    // Constructeur surcharge
    public Produit(String nom, double prix) {
        this(nom, prix, 0);
    }

    // Constructeur complet (this = cet objet)
    public Produit(String nom, double prix, int stock) {
        this.nom = nom;
        setPrix(prix);
        setStock(stock);
    }

    public String getNom() { return nom; }
    public double getPrix() { return prix; }
    public int getStock() { return stock; }

    // Setters avec validation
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

    // Prix total TTC pour une quantite donnee
    public double prixTTC(int quantite) {
        return prix * quantite * (1 + TVA);
    }

    @Override
    public String toString() {
        return nom + " - " + prix + " DA (stock: " + stock + ")";
    }

    // Deux produits sont egaux s'ils ont le meme nom
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Produit)) return false;
        return nom.equalsIgnoreCase(((Produit) o).nom);
    }

    @Override
    public int hashCode() {
        return nom.toLowerCase().hashCode();
    }
}

