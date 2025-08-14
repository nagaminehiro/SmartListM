package br.com.model;

import java.util.ArrayList;
import java.util.List;

public class ShopList {

    private List<Product> productList;

    public ShopList() {
        productList = new ArrayList<>();
    }

    public void addProduct(Product product){
        productList.add(product);
    }

}

