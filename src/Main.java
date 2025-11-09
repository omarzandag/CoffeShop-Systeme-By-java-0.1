import entity.Commande;
import entity.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import service.CommandeService; // Make sure this import is present

public class Main {
    public static void main(String[] args) {
        Product product1 = new Product(1, "MILK", 5.0);
        Product product2 = new Product(2, "black coffee", 5.0);
        Product product3 = new Product(3, "white coffee", 5.0);
        Product product4 = new Product(4, "MilkSHake", 9.0);
        Product product5 = new Product(5, "water", 1.0);
        Product product6 = new Product(6, "juice", 7.0);
        List<Product> ProductList = new ArrayList<Product>();
        ProductList.add(product1);
        ProductList.add(product2);
        ProductList.add(product3);
        ProductList.add(product4);
        ProductList.add(product5);
        ProductList.add(product6);

        boolean status = false;
        Scanner sc = new Scanner(System.in);
        // Assuming you have updated CommandeService with the fixes provided previously
        CommandeService commandeService = new CommandeService();

        List<Product> ClientList = new ArrayList<>(); // Move initialization outside the if block
        Commande cmd = new Commande();
        status = true;

        // Affiche products
        System.out.println("List of products is: ");
        for (Product p : ProductList) {
            System.out.println(p.getId() + " - " + p.getName() + " - " + p.getPrice() + " $");
        }
        System.out.println("7 - valide commande ");
        System.out.println("8 - Exit ");

        while (status == true) {
            System.out.println("Choose a product : ");
            int x = sc.nextInt();

            if (x == 8) {
                status = false;
                System.out.println("thank you , exiting");
            } else if (x == 7) {
                status = false;
                commandeService.addProducts(ClientList, cmd); // Add products to the commande object
                System.out.println("Your order :  ");
                for (Product products : cmd.getProducts()) {
                    System.out.println(products.getName() + " ");
                }
                 // Print the order
                // Make sure CalculateTotalprice in CommandeService is fixed to use cmd.getProducts()
                double ttprice = commandeService.CalculateTotalprice(cmd);
                System.out.println("Total Price: " + ttprice + " $");
            } else {
                
                List<Product> foundProducts = commandeService.setitems(x, ProductList);
                
                ClientList.addAll(foundProducts);
                
                if (foundProducts.isEmpty()) {
                    System.out.println("No Product choosen !! ");
                } else {
                     System.out.println("an item has been added to your order.");
                }
            }
        }
        sc.close(); // Good practice to close the scanner
    }
}