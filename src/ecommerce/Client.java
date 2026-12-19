package ecommerce;

public class Client {

    private String nom;
    private double solde;

    public Client(String nom, double solde) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le nom du client ne peut pas etre vide.");
        }

        // NEW: the name cannot contain digits
        for (int i = 0; i < nom.length(); i++) {
            char c = nom.charAt(i);
            if (c >= '0' && c <= '9') {
                throw new IllegalArgumentException(
                        "Le nom du client ne doit pas contenir de chiffres.");
            }
        }

        if (solde < 0 || Double.isNaN(solde) || Double.isInfinite(solde)) {
            throw new IllegalArgumentException(
                    "Le solde ne peut pas etre negatif ou invalide.");
        }

        this.nom = nom.trim();
        this.solde = solde;
    }

    // Achat d'une quantite donnee
    public Commande commander(Produit p, int quantite) throws StockInsuffisantException {

        if (p == null) {
            throw new IllegalArgumentException(
                    "Le produit ne peut pas etre null.");
        }

        if (quantite <= 0) {
            throw new IllegalArgumentException(
                    "La quantite doit etre superieure a 0.");
        }

        if (quantite > p.getStock()) {
            throw new StockInsuffisantException("Stock insuffisant pour " + p.getNom()
                    + " (demande: " + quantite + ", disponible: " + p.getStock() + ")");
        }
        double total = p.prixTTC(quantite);
        if (total > solde) {
            throw new IllegalStateException("Solde insuffisant pour payer " + String.format("%.2f", total) + " DA");
        }
        Commande c = new Commande(this, p, quantite);
        p.setStock(p.getStock() - quantite);
        solde = solde - total;
        return c;
    }

    public Commande commander(Produit p) throws StockInsuffisantException {
        return commander(p, 1);
    }

    public String getNom() {
        return nom;
    }

    public double getSolde() {
        return solde;
    }
}