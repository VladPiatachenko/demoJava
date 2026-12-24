package sumdu.edu.ua;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import sumdu.edu.ua.actors.Student;
import sumdu.edu.ua.actors.StudentFootballer;
import sumdu.edu.ua.actors.StudentOrientirer;
import sumdu.edu.ua.db.StudentDAO;

import java.sql.SQLException;
import java.util.UUID;

public class MainController {

    @FXML private TextField nameField;
    @FXML private TextField studIdField;
    @FXML private TextField groupIdField;
    @FXML private TextField extraField;
    @FXML private ComboBox<String> typeBox;

    @FXML private TextField uuidField;
    @FXML private TextArea listArea;
    @FXML private TextArea resultArea;

    private StudentDAO dao;

    @FXML
    private void initialize() {
        typeBox.getItems().addAll(
                "Student",
                "Footballer",
                "Orientirer"
        );

        typeBox.setValue("Student");
    }

    public void setDao(StudentDAO dao) throws SQLException {
        this.dao = dao;
        refreshList();
    }

    @FXML
    private void addStudent() {

        try {
            Student student;

            String name = nameField.getText();
            String extra = extraField.getText();
            int studId = Integer.parseInt(studIdField.getText());

            switch (typeBox.getValue()) {
                case "Footballer":
                    student = new StudentFootballer(name, extra);
                    break;

                case "Orientirer":
                    student = new StudentOrientirer(name, extra);
                    break;

                default:
                    student = new Student(name);
            }

            student.setStudId(studId);
            student.setGroupId(groupIdField.getText());

            dao.save(student);

            refreshList();

            resultArea.setText("Student added!");

        } catch (NumberFormatException e) {
            resultArea.setText("Invalid student ID");

        } catch (SQLException e) {
            resultArea.setText(e.getMessage());
        }
    }

    @FXML
    private void findStudent() {

        try {
            UUID uuid = UUID.fromString(uuidField.getText().trim());

            Student student = dao.findByUuid(uuid);

            if (student != null) {
                resultArea.setText(student.toString());
            } else {
                resultArea.setText("Student not found");
            }

        } catch (IllegalArgumentException e) {
            resultArea.setText("Invalid UUID");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void refreshList() throws SQLException {

        listArea.clear();

        dao.findAll().forEach(student ->
                listArea.appendText(
                        student.getName() + " | " +
                                student.getUuid() + "\n"
                )
        );
    }
}