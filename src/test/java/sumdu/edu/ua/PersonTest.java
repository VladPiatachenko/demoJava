package sumdu.edu.ua;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import sumdu.edu.ua.actors.Person;
import sumdu.edu.ua.actors.Student;

public class PersonTest {
    Person person;


    @Test
    public void newTest(){
        Assertions.assertFalse(1>2);
    }
@Test
public void createStudentFailTest(){

        Assertions.assertThrows(IllegalArgumentException.class, ()->new Student("A"));
}

}
