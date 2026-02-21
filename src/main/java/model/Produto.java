package model;

import java.math.BigDecimal;

public class Produto {
    private String name;
    private double price;
    private double peso;

    public Produto(String name, double price, double peso) {
        this.name = name;
        this.price = price;
        this.peso = peso;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
}
