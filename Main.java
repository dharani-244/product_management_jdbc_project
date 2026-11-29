public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        Product p1 = new Product(
                101,
                "Laptop",
                "Electronics",
                55000,
                5);

        Product p2 = new Product(
                102,
                "Mouse",
                "Accessories",
                500,
                30);

        dao.addProduct(p1);
        dao.addProduct(p2);

        System.out.println("\nAll Products");
        dao.viewProducts();

        System.out.println("\nSearch Product");
        dao.searchProduct(101);

        dao.updateProduct(101, 60000);

        System.out.println("\nAfter Update");
        dao.searchProduct(101);

        dao.lowStockProducts();

        dao.deleteProduct(102);

        System.out.println("\nAfter Delete");
        dao.viewProducts();
    }
}