package day3;

import java.util.*;

public class StudentGradeEvaluator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();

            Optional<String> studentLine = Optional.ofNullable(line.equals("null") ? null : line);

            String result = studentLine
                .map(s -> {
                    String[] parts = s.split(" ");
                    String gradeStr = parts.length > 1 ? parts[1] : "null";

                    return Optional.ofNullable(gradeStr.equals("null") ? null : gradeStr)
                            .map(grade -> grade)
                            .orElse("Grade Not Available");
                })
                .orElse("Student Not Found");

            System.out.println(result);
        }
    }
}

