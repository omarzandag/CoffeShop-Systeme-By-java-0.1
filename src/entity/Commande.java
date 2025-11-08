package entity;

import java.util.List;

public class Commande {
    private int id;
    private List<Product> products;
    private double totalprice;

    public Commande(int id, List<Product> products, double totalprice) {
        this.id = id;
        this.products = products;
        this.totalprice = totalprice;
    }

    public Commande() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public double getTotalprice() {
        return totalprice;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void setTotalprice(double totalprice) {
        this.totalprice = totalprice;
    }


    @Override
    public String toString() {
        return "Commande{" +
                "id=" + id +
                ", products=" + products +
                ", totalprice=" + totalprice +
                '}';
    }
}
