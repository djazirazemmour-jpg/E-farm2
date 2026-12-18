package ecommerce;

// Notre exception personnalisee : pas assez de stock
public class StockInsuffisantException extends Exception {
    public StockInsuffisantException(String message) {
        super(message);
    }
}

