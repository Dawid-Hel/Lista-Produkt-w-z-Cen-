package com.example.listaproduktowzcena;

public class List_Product {
    private String name;
    private float price;

    public List_Product(float price, String name){
        this.price = price;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Float getPrice() {
        return price;
    }
}
