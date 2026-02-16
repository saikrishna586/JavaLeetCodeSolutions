package com.javapractice.streams;


import java.util.*;
import java.util.stream.*;

class FindExpensiveProduct {

    static class Product {
        private String name;
        private double price;

        public Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() { return name; }
        public double getPrice() { return price; }

        @Override
        public String toString() {
            return String.format("%s ($%.2f)", name, price);
        }
    }

    /**
     * Find and return the most expensive product from the list.
     *
     * @param products List of Product objects
     * @return The product with the highest price
     */
    public Product findMostExpensiveProduct(List<Product> products) {

        /* using forLoop
        Product expensive = products.get(0);
        for(int i =1 ; i<products.size(); i++){
            if( expensive.getPrice()<products.get(i).getPrice())
                expensive = products.get(i);

        }
        return expensive;
        */
        // Your implementation here using Java Streams
        Optional<Product> expensiveProduct = products.stream().max(Comparator.comparingDouble(Product::getPrice));
        return expensiveProduct.orElse(null);
    }

    public static void main(String[] args) {
        FindExpensiveProduct solution = new FindExpensiveProduct();

        List<Product> products = Arrays.asList(
                new Product("Laptop", 1200.0),
                new Product("Mouse", 25.0),
                new Product("Monitor", 300.0),
                new Product("Keyboard", 75.0),
                new Product("Headphones", 150.0),
                new Product("Headphones2", 150.0)
        );

        Product result = solution.findMostExpensiveProduct(products);

        System.out.println("Most expensive product: " + result);

        // Expected output:
        // Most expensive product: Laptop ($1200.00)
    }
}
