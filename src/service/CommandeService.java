package service;

import entity.Commande;
import entity.Product;
import java.util.ArrayList;
import java.util.List;

public class CommandeService {

    public List<Product> setitems(int id ,List<Product> products){
        List<Product> pp = new ArrayList<>();
       for (Product p : products) {
        if(p.getId()==id){
            pp.add(p);
        }else{
            System.out.println("invalide Product number !!!");
        }
       }
        return pp;
    }


    public void addProducts(List<Product> products , Commande cmd){
        cmd.setProducts(products);    
    }
    

    
    public double CalculateTotalprice(Commande cmd) {
        Commande commande = new Commande();
        List<Product> productsList = commande.getProducts();
        double totalprice = 0;
        for(Product p : productsList) {
            totalprice = totalprice + p.getPrice();
        }
        return totalprice;
    }

   




}
