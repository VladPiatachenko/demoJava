package sumdu.edu.ua;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import sumdu.edu.ua.db.Database;
import sumdu.edu.ua.db.StudentDAO;

import java.sql.Connection;
import java.sql.SQLException;

public class MainApp extends Application {

    private Connection connection;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        connection = Database.getConnection();
        Database.init(connection);

        StudentDAO dao = new StudentDAO(connection);

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/main.fxml")
        );

        Scene scene = new Scene(loader.load());

        MainController controller = loader.getController();
        //Gui cont = loader.getController();
        controller.setDao(dao);

        stage.setTitle("Students");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() throws SQLException {
        if (connection != null) {
            connection.close();
        }
    }

}