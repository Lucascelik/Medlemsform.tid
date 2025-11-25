import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;


public class Main extends Application {

    private int seconds = 0;
    private Timeline timeline;

    @Override
    public void start(Stage stage){

    TextField firstNameField = new TextField();
    TextField lastNameField = new TextField();
    TextField phoneField = new TextField();
    TextField addressField = new TextField();

    GridPane form = new GridPane();
    form.setPadding(new Insets(10));
    form.setHgap(10);
    form.setVgap(10);

    form.add(new Label("Förnamn:"), 0, 0);
    form.add(firstNameField, 1, 0);

    form.add(new Label("Efternamn:"), 0,1 );
    form.add(lastNameField, 1,1);

    form.add(new Label("Telefon:"),0,2);
    form.add(phoneField,1,2);

    form.add(new Label("Adress:"),0,3);
    form.add(addressField,1,3);

    Button saveButton = new Button("Spara medlem");
    form.add(saveButton,1,4);
    }

}