package org.example.better.v2;

public class Main {
    public static void main(String[] args) {
        Product p=Product.getBuilder()
                .setName("ipnon")
                .setPrice(2335)
                .build();
    }
}
