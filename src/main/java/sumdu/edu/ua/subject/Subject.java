package sumdu.edu.ua.subject;

import sumdu.edu.ua.enums.Syllabus;

public class Subject {

    private final int id;
    private final String name;
    private int studScore;

    public Subject(Syllabus syllabus) {
        this(syllabus, 0);
    }

    public Subject(Syllabus syllabus, int studScore) {
        this.id = syllabus.getId();
        this.name = syllabus.toString();
        this.studScore = studScore;
    }

    public Subject(Subject subject) {
        this.id = subject.id;
        this.name = subject.name;
        this.studScore = subject.studScore;
    }

    public void setStudScore(int studScore) {
        this.studScore = studScore;
    }

    public int getStudScore() {
        return studScore;
    }

    @Override
    public String toString() {
        return name + ": " + studScore;
    }
}