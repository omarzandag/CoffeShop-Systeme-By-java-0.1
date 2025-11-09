package service;

import entity.Commande;
import entity.Product;
import java.util.ArrayList;
import java.util.List;

public class CommandeService {

    public List<Product> setitems(int id, List<Product> products) {
        List<Product> pp = new ArrayList<>();
        boolean found = false; // Flag to track if any match was found

        for (Product p : products) {
            if (p.getId() == id) {
                pp.add(p);
                found = true; // Set flag to true if a match is found
            }else{
                //System.out.println("invalide Product number !!!");
            }
        }

        // Print error message only if no matches were found after checking all products
        //if (!found) {
         //   System.out.println("invalide Product number !!!");
        ////}

        return pp;
    }


    public void addProducts(List<Product> products , Commande cmd){
        cmd.setProducts(products);    
    }
    

    
    public double CalculateTotalprice(Commande cmd) {
        // Get the products list from the provided Commande object (cmd)
        List<Product> productsList = cmd.getProducts();

        // Handle the case where the list might be null
        if (productsList == null) {
            System.out.println("Commande has no product list.");
            return 0.0;
        }

        double totalprice = 0;
        // Iterate through the correct list (cmd.getProducts())
        for (Product p : productsList) {
            totalprice += p.getPrice(); // Add the price of each product
        }
        return totalprice;
    }

   




}
