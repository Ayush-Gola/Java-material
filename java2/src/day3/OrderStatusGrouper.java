package day3;

import java.util.*;
import java.util.stream.*;

class Order {
    int orderId;
    String customerName;
    String status;

    public Order(int orderId, String customerName, String status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.status = status;
    }
}

public class OrderStatusGrouper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<Order> orders = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().split(" ");
            int orderId = Integer.parseInt(parts[0]);
            String customerName = parts[1];
            String status = parts[2];

            orders.add(new Order(orderId, customerName, status));
        }

        Map<String, List<Integer>> grouped = orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.status,
                        LinkedHashMap::new, // maintain input order
                        Collectors.mapping(order -> order.orderId, Collectors.toList())
                ));

        grouped.forEach((status, ids) -> {
            System.out.println(status + ": " + ids);
        });
    }
}

