package org.capeph;

import java.util.ArrayList;
import java.util.List;

import static org.capeph.OrderSelector.Criteria.MAX_VALUE;
import static org.capeph.OrderSelector.Criteria.MIN_VALUE;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();
//        orders.add(new Order(1, 10, 25)); // size: 10, value: 25.0
//        orders.add(new Order(2, 20, 30)); // size: 20, value: 60.0
//        orders.add(new Order(3, 15, 40)); // size: 15, value: 60.0
//        orders.add(new Order(4, 5,  10)); // size: 5,  value: 5.0

        orders.add(new Order(1, 3, 19));
        orders.add(new Order(2, 5, 23));
        orders.add(new Order(3, 2, 21));
        orders.add(new Order(4, 7, 22));
        orders.add(new Order(5, 4, 24));
        orders.add(new Order(6, 2, 22));
        orders.add(new Order(7, 9, 21));
        orders.add(new Order(8, 5, 24));

        int targetQuantity = 23;

        List<Order> result = OrderSelector.selectBestOrders(orders, targetQuantity, MIN_VALUE);

        System.out.println("Target Quantity: " + targetQuantity);
        System.out.println("Selected Orders:");
        int totalSize = 0;
        double totalValue = 0;
        for (Order o : result) {
            System.out.println(o + " -> Total Value: " + o.getQuantity().getValue());
            totalSize += o.getQuantity().getValue();
            totalValue += o.getPrice().getValue() * o.getPrice().getValue();
        }
        System.out.println("Achieved Size: " + totalSize + " (Distance: " + Math.abs(totalSize - targetQuantity) + ")");
        System.out.println("Achieved Value: " + totalValue);
    }



}