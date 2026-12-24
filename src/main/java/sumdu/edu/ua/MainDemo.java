package sumdu.edu.ua;
import sumdu.edu.ua.actors.Student;
import sumdu.edu.ua.actors.University;
import sumdu.edu.ua.exception.DoublicateInCollectionException;
import sumdu.edu.ua.exception.MissingObjectUpdateException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MainDemo {
    public static void main(String[] args) throws DoublicateInCollectionException, MissingObjectUpdateException {
/*
        Student s1 = new Student(1, "Alex", 19);
        Student s2 = new Student(2, "John", 17);
        Student s3 = new Student(3, "Kate", 20);
        Student s4 = new Student(4, "Anna", 16);

        List<Student> students = new ArrayList<>();

        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);

        // Пошук об'єкта в колекції

        System.out.println(students.contains(s1)); // true
        System.out.println(students.indexOf(s1));  // 0
        System.out.println(students.get(0));

        Student copy = new Student(1, "Alex", 19);

        System.out.println(s1 == copy);            // false
        System.out.println(s1.equals(copy));       // true
        System.out.println(students.contains(copy)); // true


        // Модифікація об'єкта

        s1.setName("Alexander");

        System.out.println(s1);
        System.out.println(students.get(0));

        System.out.println("~~~~~~~~~~~~");
        // Заміна об'єкта в колекції

        Student replacement = new Student(1, "Bob", 21);

        students.set(0, replacement);

        System.out.println(s1);              // Alexander
        System.out.println(students.get(0)); // Bob


        // Видалення за індексом

        Student removed = students.remove(0);

        System.out.println(removed);
        System.out.println(students);


        // Видалення за об'єктом

        System.out.println(students.remove(s2)); // true
        System.out.println(students.remove(s2)); // false
*/
        University university = new University();
        List<Student> list = university.generateStudents(5);
        university.printDebug();
        Student student = new Student("Rookie");
        Student student2 = new Student("Rookie");
        Student student3 = new Student("Rookie");


        System.out.println(university.update(list.get(3),student));
        System.out.println(university.update(student2,student));
        university.printDebug();


    }
}