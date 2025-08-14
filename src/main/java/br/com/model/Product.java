package br.com.model;

public class Product {
    private String name;
    private int quantidade;
    private double price;


    public Product(String name, int quantidade, double price) {
        this.name = name;
        this.quantidade = quantidade;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " - " + quantidade + " unidades - R$ " + price;
    }
}
