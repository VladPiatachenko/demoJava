package sumdu.edu.ua;

import org.apache.commons.lang3.RandomStringUtils;
import sumdu.edu.ua.actors.Student;
import sumdu.edu.ua.actors.StudentFootballer;
import sumdu.edu.ua.actors.StudentOrientirer;
import sumdu.edu.ua.actors.University;
import sumdu.edu.ua.enums.Syllabus;
import sumdu.edu.ua.subject.Subject;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {



    public static void main(String[] args) throws SQLException, IOException {
        try(Connection connection = Database.getConnection();
            Scanner scanner=new Scanner(System.in)) {
            Database.init(connection);
            System.out.println("Connected!");

            StudentDAO dao = new StudentDAO(connection);

            // dao.createTable();

            if (dao.findAll().isEmpty()) {

                Student s1 = new Student("Jon Snow");
                s1.setStudId(123);
                s1.setGroupId("watch");
                dao.save(s1);

                Student s2 = new StudentFootballer("Harry Potter","Snitch");
                s2.setStudId(42);
                s2.setGroupId("wizard");
                dao.save(s2);

                Student s3 = new StudentOrientirer("Bilbo Baggins","The One Ring");
                s3.setStudId(35);
                s3.setGroupId("hobbit");
                dao.save(s3);

                Student s4 = new Student("bilbo baggins");
                s4.setStudId(35);
                s4.setGroupId("hobbit");
                dao.save(s4);
            }


            University.printStudents(dao.findAll());
            System.out.println("~~~~~~~~StudId:~~~~~~~");
            //University.printSortedStudents(dao.findAll());

            University.sortByStudId(dao.findAll());
            System.out.println("~~~~~~~~~GroupId:~~~~~~");
            University.sortByGroupId(dao.findAll());



        }
    }
}
