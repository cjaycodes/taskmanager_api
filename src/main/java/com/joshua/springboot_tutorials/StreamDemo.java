package com.joshua.springboot_tutorials;

import java.util.*;


/*public class Collections {
    public static void main(String[] args) {


        List<String> students = new ArrayList<>();
        students.add("James");
        students.add("John");


        Set<String> courses = new HashSet<>();
        List<String> names1 = new LinkedList<>();

        Map<String, String> books = new HashMap<>();
        books.put("Charles Dickens", "Oliver Twist");
        System.out.println(books.get("Charles Dickens"));

        Map<String, Integer> students1 = new HashMap<>();
        students1.put("Bob",102);
        students1.put("Charlie", 103);

        System.out.println(students1.get("Bob"));
        System.out.println(students1.get("Charlie"));

        List<String> boys = new ArrayList<>();
        boys.add("Joshua");
        boys.add("Emmanuel");
        boys.add("Gideon");

        for (String boy : boys){
            System.out.println(boy);*/
public class StreamDemo {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Bob", 25));
        students.add(new Student("Alice", 18));
        students.add(new Student("David", 30));
        students.add(new Student("Charlie", 22));

      List<String> names = students.stream()
              .filter(s-> s.getAge() > 20)
              .map(Student::getName)
              .toList();

    }
}