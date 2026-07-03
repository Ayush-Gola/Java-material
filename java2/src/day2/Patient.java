package day2;

import java.util.*;

import java.util.function.Function;

class Risk {
    public static String calculate(int age) {
        if (age < 30) return "Low";
        else if (age <= 60) return "Medium";
        else return "High";
    }
}
public class Patient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] inputs = sc.nextLine().split(" ");
        Function<Integer, String> riskFunction = Risk::calculate; 

        for (String s : inputs) {
            int age = Integer.parseInt(s);
            System.out.print(riskFunction.apply(age) + " ");
        }
    }
}
