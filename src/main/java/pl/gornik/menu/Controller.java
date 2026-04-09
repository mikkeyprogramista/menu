package pl.gornik.menu;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

import java.net.URL;
import java.util.ResourceBundle;

public class Controller implements Initializable {

    @FXML
    private AnchorPane pane;

    @FXML
    private MenuItem menuClose;

    @FXML
    private MenuItem menuImage;

    @FXML
    private MenuItem menuColor;

    @FXML
    private MenuItem menuText;

    @FXML
    private MenuItem menuAbout;

    @FXML
    private Group groupImage;

    @FXML
    private ImageView imageView;

    @FXML
    private Group groupColor;

    @FXML
    private ColorPicker colorPicker;

    @FXML
    private Circle circle;

    @FXML
    private Group groupText;

    @FXML
    private Group groupStart;

    @FXML
    private MenuItem menuStart;

    @FXML
    private Button btnLock;

    @FXML
    private Group groupAbout;

    @FXML
    private TextArea textArea;

    private Group[] groups;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        groups = new Group[] { groupAbout, groupColor, groupText, groupImage, groupStart };

        menuAbout.setOnAction(actionEvent -> showGroup(groupAbout));
        menuColor.setOnAction(actionEvent -> showGroup(groupColor));
        menuImage.setOnAction(actionEvent -> showGroup(groupImage));
        menuText.setOnAction(actionEvent -> showGroup(groupText));
        menuStart.setOnAction(actionEvent -> showGroup(groupStart));
        menuClose.setOnAction(actionEvent -> Platform.exit());

        colorPicker.valueProperty().addListener((observableValue, color, newColor) -> {
            circle.setFill(newColor);
        });

        btnLock.setOnAction(actionEvent -> {
            textArea.setDisable(!textArea.isDisabled());
        });
    }

    private void showGroup(Group group) {
        for (var g : groups) {
            g.setVisible(g == group);
        }
    }
}
