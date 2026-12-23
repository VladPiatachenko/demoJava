package sumdu.edu.ua.subject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Main2 {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Anna", 19, 95));
        students.add(new Student("John", 21, 75));
        students.add(new Student("Alex", 18, 85));
        students.add(new Student("Kate", 20, 55));
        students.add(new Student("Mark", 17, 48));

        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("~~~");


        Predicate<Student> isAdult = s -> s.getAge() >= 18;
        Predicate<Student> isExcellent = s -> s.getGrade() >= 90;

        System.out.println(isAdult.test(students.get(0)));
        System.out.println(isExcellent.test(students.get(0)));


        // 11. Передавання поведінки в метод

        printStudents(students, s -> s.getAge() >= 18);

        printStudents(students, s -> s.getGrade() >= 80);

        printStudents(students, s -> s.getName().startsWith("A"));


        // 12. Комбінування умов

        printStudents(students, isAdult.and(isExcellent));

        printStudents(students, isAdult.or(isExcellent));

        printStudents(students, isAdult.negate());


        // 13. Використання зовнішньої змінної

        int minGrade = 75;

        printStudents(students, s -> s.getGrade() >= minGrade);

        // minGrade = 80;  // Помилка компіляції


        // 14. Видалення елементів за умовою

        students.removeIf(s -> s.getGrade() < 60);

        students.forEach(System.out::println);


    }

    public static void printStudents(List<Student> students,
                                     Predicate<Student> condition) {

        for (Student student : students) {
            if (condition.test(student)) {
                System.out.println(student);
            }
        }


        @FunctionalInterface
        interface Operation {
            int calculate(int a, int b);
        }
    }
    static class Student {

        private String name;
        private int age;
        private int grade;

        public Student(String name, int age, int grade) {
            this.name = name;
            this.age = age;
            this.grade = grade;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public int getGrade() {
            return grade;
        }

        @Override
        public String toString() {
            return name + ", age: " + age + ", grade: " + grade;
        }
    }
}