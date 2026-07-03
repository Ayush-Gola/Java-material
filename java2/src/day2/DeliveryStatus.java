package day2;

import java.util.*;

class Delivery {
    public void notify(String status) {
        System.out.println("Status: " + status);
    }
}

public class DeliveryStatus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] statuses = input.split(" ");

        Delivery service = new Delivery();

        Arrays.asList(statuses).forEach(service::notify);
    }
}

