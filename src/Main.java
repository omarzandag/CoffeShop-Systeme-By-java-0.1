import entity.Commande;
import entity.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import service.CommandeService;

public class Main {
    public static void main(String[] args) {
        Product product1 = new Product(1,"MILK",5.0);
        Product product2 = new Product(2,"black coffee",5.0);
        Product product3 = new Product(3,"white coffee",5.0);
        Product product4 = new Product(4,"MilkSHake",9.0);
        Product product5 = new Product(5,"water",1.0);
        Product product6 = new Product(6,"juice",7.0);
        List<Product> ProductList = new ArrayList<Product>();
        ProductList.add(product1);
        ProductList.add(product2);
        ProductList.add(product3);
        ProductList.add(product4);
        ProductList.add(product5);
        ProductList.add(product6);

        boolean status = false;
        Scanner sc = new Scanner(System.in);
        CommandeService commandeService = new CommandeService();


            List<Product> ClientList = new ArrayList<>();
            Commande cmd = new Commande();
            status = true;
                            // affiche products
            System.out.println("List of products is: ");
            for(Product p : ProductList){
            System.out.println(p.getId() + " - " + p.getName() + " - " + p.getPrice() + " $");
            }
            System.out.println("7 - valide commande ");
            System.out.println("8 - Exit ");
            while (status == true) { 
                System.out.println("Choose a product : ");
                int x = sc.nextInt();
                if(x == 8){
                    status = false;
                    System.out.println("thank you , exiting");
                }else if(x == 7){
                    status = false;
                    double ttprice = commandeService.CalculateTotalprice(cmd);
                    System.out.println(ttprice);
                }else{
                    commandeService.setitems(x, ClientList);
                    System.out.println(ClientList.get(x));
                    commandeService.addProducts(ClientList,cmd);
                    System.err.println(cmd.toString());
                }


        }
    }
}