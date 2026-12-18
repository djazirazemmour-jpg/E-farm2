package ecommerce;


public class Client {

    private String nom;
    private double solde;

    public Client(String nom, double solde) {
        this.nom = nom;
        this.solde = solde;
    }

    // Achat d'une quantite donnee
    public Commande commander(Produit p, int quantite) throws StockInsuffisantException {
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

    public String getNom() { return nom; }
    public double getSolde() { return solde; }
}

