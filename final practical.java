import java.sql.*;
import java.util.Scanner;

public class ProductApp {

    // Change credentials according to your MySQL setup
    static final String URL = "jdbc:mysql://localhost:3306/productdb";
    static final String USER = "root";
    static final String PASSWORD = "LALu@078";

    static Connection conn;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connected to MySQL Database!");

            int choice;
            do {
                System.out.println("\n==== PRODUCT CRUD MENU ====");
                System.out.println("1. Add Product");
                System.out.println("2. View Products");
                System.out.println("3. Update Product");
                System.out.println("4. Delete Product");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1 -> addProduct();
                    case 2 -> viewProducts();
                    case 3 -> updateProduct();
                    case 4 -> deleteProduct();
                    case 5 -> System.out.println("👋 Exiting...");
                    default -> System.out.println("❌ Invalid choice!");
                }
            } while (choice != 5);

            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // --- CREATE ---
    private static void addProduct() throws SQLException {
        System.out.print("Enter product name: ");
        sc.nextLine(); // consume newline
        String name = sc.nextLine();
        System.out.print("Enter price: ");
        double price = sc.nextDouble();
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        String sql = "INSERT INTO product (name, price, quantity) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, name);
        ps.setDouble(2, price);
        ps.setInt(3, qty);

        int rows = ps.executeUpdate();
        System.out.println(rows + " product(s) added successfully!");
    }

    // --- READ ---
    private static void viewProducts() throws SQLException {
        String sql = "SELECT * FROM product";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n--- Product List ---");
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id") +
                    ", Name: " + rs.getString("name") +
                    ", Price: " + rs.getDouble("price") +
                    ", Quantity: " + rs.getInt("quantity"));
        }
    }

    // --- UPDATE ---
    private static void updateProduct() throws SQLException {
        System.out.print("Enter product ID to update: ");
        int id = sc.nextInt();
        System.out.print("Enter new price: ");
        double price = sc.nextDouble();
        System.out.print("Enter new quantity: ");
        int qty = sc.nextInt();

        String sql = "UPDATE product SET price = ?, quantity = ? WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDouble(1, price);
        ps.setInt(2, qty);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();
        System.out.println(rows + " product(s) updated!");
    }

    // --- DELETE ---
    private static void deleteProduct() throws SQLException {
        System.out.print("Enter product ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM product WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);

        int rows = ps.executeUpdate();
        System.out.println(rows + " product(s) deleted!");
    }
}
