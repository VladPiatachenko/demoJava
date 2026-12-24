package sumdu.edu.ua;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import sumdu.edu.ua.actors.Student;
import sumdu.edu.ua.actors.University;
import sumdu.edu.ua.exception.DoublicateInCollectionException;
import sumdu.edu.ua.exception.MissingObjectUpdateException;

public class UniversityTest {
    @Test
    public void updateExceptionTest(){
        University uni = new University();
        uni.generateStudents(5);
        Student duplicate = new Student("Duplicate");
        Exception e=Assertions.assertThrows(MissingObjectUpdateException.class,()->uni.update(duplicate,duplicate));
        Assertions.assertEquals("No object in collection to updateStudent{id=0, name='Duplicate', groupId='null', studId=0, subjects=[]}",e.getMessage());

    }
    @Test
    public void updateDuplicateExceptionTest() {
        University uni = new University();
        uni.generateStudents(5);

        Student first = uni.getStudents().get(0);
        Student second = uni.getStudents().get(1);

        Exception e = Assertions.assertThrows(
                DoublicateInCollectionException.class,
                () -> uni.update(first, second)
        );

        Assertions.assertEquals(
                "Upd on list failed: doublicate object in collection",
                e.getMessage()
        );
    }
}
