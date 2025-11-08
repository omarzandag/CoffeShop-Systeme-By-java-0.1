package service;

import entity.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CommandeServiceTest {

    CommandeService commandeService = new CommandeService();

    public static void init(){
        Product product1 = new Product(1,"MILK",5);
        Product product2 = new Product(2,"black coffee",5);
        Product product3 = new Product(3,"white coffee",5);
        Product product4 = new Product(4,"MilkSHake",9);
        Product product5 = new Product(5,"water",1);
        Product product6 = new Product(6,"juice",7);
        List<Product> ProductList = new ArrayList<Product>();
        ProductList.add(product1);
        ProductList.add(product2);
        ProductList.add(product3);
        ProductList.add(product4);
        ProductList.add(product5);
        ProductList.add(product6);

        System.out.println("List of products is: ");
        for(Product p : ProductList){
            System.out.println(p.getId() + " - " + p.getName() + " - " + p.getPrice() + " $");
        }
        System.out.println("7 - valide commande ");
        System.out.println("8 - Exit ");
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        init();
        int x = 0;
        while(x != 8){
            System.out.println("enter the num of products : ");
            init();
            x = sc.nextInt();
        }
    }

}
