package sumdu.edu.ua;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;

import java.util.ArrayList;
import java.util.List;

public class Gui {

    @FXML
    public ListView list1;
    @FXML
    Button button1;


    public void clickButton(ActionEvent actionEvent) {
        List<String> temp=new ArrayList<String>();
        temp.add("hello");
        temp.add("world");
        ObservableList list = FXCollections.observableList(temp);

        list1.setItems(list);
    }
}
