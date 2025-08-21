package Streams;

import java.net.CookieHandler;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class Student {
    String name;
    int age;
    double grade;
    String department;

    Student(String name, int age, double grade, String department) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.department = department;
    }

    public String toString() {
        return name + " (" + department + ", " + grade + ")";
    }
    public static void main(String[] args) {
        List<Student> students = List.of(
    new Student("Alice", 20, 85.5, "Computer Science"),
    new Student("Bob", 22, 78.0, "Electronics"),
    new Student("Charlie", 21, 92.3, "Computer Science"),
    new Student("David", 23, 67.8, "Mechanical"),
    new Student("Eva", 20, 88.0, "Computer Science"),
    new Student("Frank", 24, 72.5, "Electronics"),
    new Student("Grace", 22, 91.0, "Mechanical"),
    new Student("Hannah", 21, 95.2, "Computer Science"),
    new Student("Ian", 20, 60.5, "Civil"),
    new Student("Jane", 23, 77.7, "Civil")
);
        // List<String> names=students.stream().map(stu -> stu.name).collect(Collectors.toList());
        // System.out.println(names);

        // double avg=students.stream().mapToDouble(stu->stu.grade).average().orElse(0.0);
        // System.out.println(avg);

        Map<String, List<Student>> byDept = students.stream()
    .collect(Collectors.groupingBy(student -> student.department));
    System.out.println(byDept.toString());

    // Map<String, Optional<Student>> topScorers = students.stream()
    // .collect(Collectors.groupingBy(
    //     s -> s.department,
    //     Collectors.maxBy(Comparator.comparingDouble(s -> s.grade))
    // ));

    // System.out.println(topScorers.toString());

    // Map<String,Double> avgGrad=students.stream().collect(Collectors.groupingBy(stu->stu.department,
    //           Collectors.averagingDouble(stu->stu.grade)));

    //           System.out.println(avgGrad.toString());

    List<String> sortStu=students.stream().sorted((a,b)->Double.compare(b.grade, a.grade)).map(stu->stu.name).collect(Collectors.toList());
    System.out.println(sortStu);








    }
}