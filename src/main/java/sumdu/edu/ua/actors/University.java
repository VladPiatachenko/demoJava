package sumdu.edu.ua.actors;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.apache.commons.lang3.RandomStringUtils;
import sumdu.edu.ua.enums.Syllabus;
import sumdu.edu.ua.exception.DoublicateInCollectionException;
import sumdu.edu.ua.exception.MissingObjectUpdateException;
import sumdu.edu.ua.subject.Subject;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.*;
import java.util.logging.Logger;

public class University {
    Logger logger = Logger.getLogger(University.class.getName());
    String name;
    static final Random random = new Random();
    protected ArrayList<Student> students;
    public University() {}
    static int nextID=0;

    public static void sortByStudId(List<Student> students){
        Comparator<Student> cmp = (o1, o2) -> Integer.compare(o2.getStudId(),o1.getStudId());
        students.sort(cmp);
        printStudents(students);
    }

    public static void sortByGroupId(List<Student> students){
        /*Comparator<Student> cmp = new Comparator<Student>() {

            @Override
            public int compare(Student o1, Student o2) {
                return o1.getGroupId().compareTo(o2.getGroupId());
            }
        };*/
        students.sort((o1, o2) -> o1.getGroupId().compareTo(o2.getGroupId()));
        printStudents(students);

    }

    public boolean insertStudent(int index, Student stud){
        if(!this.students.contains(stud)) {
            this.students.add(index,stud);
        return true;}

        return false;
    }

    public List<Student> generateStudents(int count) {

        logger.info("Genetation initiated for "+count+" students");

        this.students=new ArrayList<Student>();
        for (int i = 0; i < count; i++) {

            String name = RandomStringUtils.randomAlphabetic(10);
            String attribute = RandomStringUtils.randomAlphanumeric(5);

            Student student;

            if (i % 2 == 0) {
                student = new StudentFootballer(name, attribute);
            } else {
                student = new StudentOrientirer(name, attribute);
            }

            student.setGroupId("KN-" + (random.nextInt(3) + 1));
            student.setSubs(generateSubjects());
            student.setId(nextID++);

            this.students.add(student);
        }

        return this.students;
    }

    public ArrayList<Subject> generateSubjects() {

        ArrayList<Subject> subjects = new ArrayList<>();

        int minScore = random.nextBoolean() ? 60 : 90;

        subjects.add(new Subject(
                Syllabus.JavaOOP,
                random.nextInt(101 - minScore) + minScore
        ));

        subjects.add(new Subject(
                Syllabus.IIT,
                random.nextInt(101 - minScore) + minScore
        ));

        subjects.add(new Subject(
                Syllabus.MPF,
                random.nextInt(101 - minScore) + minScore
        ));

        return subjects;
    }

    public List<Student> searchExcellentStudents() {

        List<Student> result = new ArrayList<>();

        for (Student student : this.students) {

            if (student.getSubs().isEmpty()) {
                continue;
            }

            boolean excellent = true;

            for (Subject subject : student.getSubs()) {

                if (subject.getStudScore() < 90) {
                    excellent = false;
                    break;
                }
            }

            if (excellent) {
                result.add(student);
            }
        }

        return result;
    }

    public static void printStudents(List<Student> students) {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    public static void printSortedStudents(List<Student> students) {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        Collections.sort(students);

        for (Student student : students) {
            System.out.println(student);
        }
    }

    public void saveToJson(String fileName) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try {
            FileWriter writer = new FileWriter(fileName);
            gson.toJson(this.students, writer);
            writer.close(); }
        catch (IOException e) {
            System.out.println("Помилка запису: " + e.getMessage());
            logger.warning(e.getMessage());
    }
    }

    public ArrayList<Student> loadFromJson(String fileName) {
        Gson gson = new Gson();
        ArrayList<Student> sutds = new ArrayList<Student>();
        try {
            FileReader reader = new FileReader(fileName);
            Type listType = new TypeToken<ArrayList<Student>>() {}.getType();
            sutds = gson.fromJson(reader, listType);
            reader.close();
            if (sutds == null) {
                sutds = new ArrayList<Student>(); }
        }
        catch (IOException e) {
            System.out.println("Помилка читання: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Помилка обробки JSON: " + e.getMessage());
        }
        return sutds;
    }

    public boolean add(Student student) {
        if (this.students.contains(student)) {
            return false;
        }

        return this.students.add(student);
    }





    public boolean update(Student existingStudent, Student newStudent) throws DoublicateInCollectionException, MissingObjectUpdateException {
        int index = this.students.indexOf(existingStudent);

        if (index == -1) {
            logger.warning("Object is not found:"+existingStudent);
                throw new MissingObjectUpdateException("No object in collection to update"+existingStudent.toString());
            //return false;
        }

        if (!existingStudent.equals(newStudent)
                && this.students.contains(newStudent)) {
            logger.warning("Upd on list failed: doublicate object in collection:"+newStudent.toString());
            throw new DoublicateInCollectionException("Upd on list failed: doublicate object in collection");

        }

        this.students.set(index, newStudent);
        logger.info("Updated student: "+newStudent);
        return true;
    }







    public boolean delete(Student student) {
        return students.remove(student);
    }

    public void printDebug(){
        for (Student student : this.students) {
            System.out.println(student);
        }
    }

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }
}
