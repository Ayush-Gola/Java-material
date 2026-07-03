package day3;

import java.util.Optional;

public class OptionalExamples {
    public static void main(String[] args) {
        // 1. empty()
        Optional<String> emptyOpt = Optional.empty();
        System.out.println("empty(): " + emptyOpt); 

        // 2. of()
        Optional<String> nameOpt = Optional.of("Ayush");
        System.out.println("of(): " + nameOpt.get()); 

        // 3. ofNullable()
        Optional<String> nullableOpt = Optional.ofNullable(null);
        System.out.println("ofNullable(): " + nullableOpt); 

        // 4. get()
        Optional<String> getOpt = Optional.of("Java");
        System.out.println("get(): " + getOpt.get()); 

        // 5. isPresent()
        System.out.println("isPresent(): " + nameOpt.isPresent());

        // 6. isEmpty()
        System.out.println("isEmpty(): " + emptyOpt.isEmpty());

        // 7. ifPresent()
        nameOpt.ifPresent(val -> System.out.println("ifPresent(): Hello " + val)); 

        // 8. orElse()
        String defaultName = nullableOpt.orElse("Default");
        System.out.println("orElse(): " + defaultName); 

 
    }
}

