package sumdu.edu.ua.actors;

import sumdu.edu.ua.Identifiable;
import sumdu.edu.ua.subject.Subject;
import java.util.ArrayList;
import java.util.UUID;

public class Student extends Person implements Identifiable {

    protected int id;
    //private static int nextId = 0;

    protected String groupId;
    private int studId;
    protected ArrayList<Subject> subs;
    private UUID uuid = UUID.randomUUID();
    int age;

    public Student(int i, String name, int age) {
        this.id = i;
        this.name=name;
        this.age=age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Student(String name) {
        if(name.length()<3||name.length()>20){throw new IllegalArgumentException("Less then 3 or more then 20 will cause exception");}
        else{
            this.name = name;}

        //this.id = ++nextId;
        this.studId = this.id;
        this.subs = new ArrayList<>();
    }

    public Student(Student student) {
        this.name = student.name;

        //this.id = ++nextId;
        this.groupId = student.groupId;
        this.studId = student.studId;
        this.subs = new ArrayList<>();

        for (Subject subject : student.subs) {
            this.subs.add(new Subject(subject));
        }
    }

    public ArrayList<Subject> getSubs() {
        return subs;
    }

    public void setSubs(ArrayList<Subject> subs) {
        this.subs = subs;
    }

    public int getStudId() {
        return studId;
    }

    public void setStudId(int studId) {
        this.studId = studId;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }


    @Override
    public void introduceYourself() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", groupId='" + groupId + '\'' +
                ", studId=" + studId +
                ", subjects=" + subs +
                '}';
    }

    @Override
    public int compareTo(Person o) {
        return o.name.compareTo(this.name);
    }

    public UUID getUuid() {
        return uuid;
    }
    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}