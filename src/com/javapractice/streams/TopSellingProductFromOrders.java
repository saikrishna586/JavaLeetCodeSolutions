package com.javapractice.streams;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TopSellingProductFromOrders {


    // Product record (or class with name and quantitySold fields/methods)
    public record Product(String productName, int quantitySold) {}

    // Order record (or class with a List<Product> field/method)
    public record Order(String orderId, List<Product> products) {}

    public static void main(String[] args) {

        List<Order> orders = List.of(
                new Order("1", List.of(new Product("Laptop", 1), new Product("Mouse", 2))),
                new Order("2", List.of(new Product("Laptop", 2), new Product("Keyboard", 6))),
                new Order("3", List.of(new Product("Mouse", 5), new Product("Laptop", 1)))
        );

        List<Map.Entry<String,Integer>> topSellingProduct = findTopSellingProduct(orders,2);
        System.out.println("The top-selling product is: " + topSellingProduct);

    }

    public static List<Map.Entry<String,Integer>> findTopSellingProduct(List<Order> orderList, Integer n){
        Stream<Product> productStream =   orderList.stream().flatMap(order -> order.products().stream());

        Map<String,Integer>  mapProduct = productStream.collect(Collectors.groupingBy(Product::productName,
                Collectors.summingInt(Product::quantitySold)));
        List<Map.Entry<String,Integer>> productList = mapProduct.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).limit(2).collect(Collectors.toList());



        return  productList;
        /*
        Stream<Product> productsList = orderList.stream().flatMap(order -> order.products().stream());

        Map<String,Integer> productMap = productsList.collect(Collectors.groupingBy(Product::productName,
                Collectors.summingInt(Product::quantitySold)));

        List<Map.Entry<String,Integer>>  topProductList =   productMap.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).limit(n).collect(Collectors.toList());

        return topProductList;
*/



    }
}
