public interface ProductOperations {

    void addProduct(Product product);

    void viewProducts();

    void searchProduct(int productId);

    void updateProduct(int productId, double price);

    void deleteProduct(int productId);
}