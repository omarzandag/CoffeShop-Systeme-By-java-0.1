package service;

import entity.Commande;
import entity.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CommandeService {

    public double CalculateTotalprice(Commande cmd) {
        Commande commande = new Commande();
        List<Product> productsList = commande.getProducts();
        double totalprice = 0;
        for(Product p : productsList) {
            totalprice = totalprice + p.getPrice();
        }
        return totalprice;
    }

    public int additem(int p ,List<Product> products,Commande cmd) {
        if()
        return 1;
    }









}
