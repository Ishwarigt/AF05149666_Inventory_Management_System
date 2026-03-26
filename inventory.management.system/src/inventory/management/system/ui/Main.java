package inventory.management.system.ui;

import inventory.management.system.dao.ProductDAO;
import inventory.management.system.model.Product;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();
        int choice;

        do {
            System.out.println("\n--- Inventory Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Product Name: "); String name = sc.nextLine();
                    System.out.print("Quantity: "); int qty = sc.nextInt();
                    System.out.print("Price: "); double price = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Supplier: "); String supplier = sc.nextLine();
                    dao.addProduct(new Product(name, qty, price, supplier));
                    break;

                case 2:
                    List<Product> products = dao.getAllProducts();
                    System.out.println("\nID | Name | Quantity | Price | Supplier");
                    for (Product p : products) {
                        System.out.println(p.getId() + " | " + p.getName() + " | " + p.getQuantity() + " | " + p.getPrice() + " | " + p.getSupplier());
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID to update: "); int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Name: "); String newName = sc.nextLine();
                    System.out.print("New Quantity: "); int newQty = sc.nextInt();
                    System.out.print("New Price: "); double newPrice = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("New Supplier: "); String newSupplier = sc.nextLine();
                    Product updatedProduct = new Product(newName, newQty, newPrice, newSupplier);
                    updatedProduct.setId(updateId);
                    dao.updateProduct(updatedProduct);
                    break;

                case 4:
                    System.out.print("Enter Product ID to delete: "); int deleteId = sc.nextInt();
                    dao.deleteProduct(deleteId);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}