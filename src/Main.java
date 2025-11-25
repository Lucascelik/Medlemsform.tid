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
    public void start(Stage stage) {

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

        form.add(new Label("Efternamn:"), 0, 1);
        form.add(lastNameField, 1, 1);

        form.add(new Label("Telefon:"), 0, 2);
        form.add(phoneField, 1, 2);

        form.add(new Label("Adress:"), 0, 3);
        form.add(addressField, 1, 3);

        Button saveButton = new Button("Spara medlem");
        form.add(saveButton, 1, 4);


        TextArea memberArea = new TextArea();
        memberArea.setEditable(false);
        memberArea.setPrefRowCount(5);


        Label timerLabel = new Label("00:00:00");
        timerLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button startBtn = new Button("Start");
        Button stopBtn = new Button("Stop");

        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            seconds++;
            timerLabel.setText(formatTime(seconds));
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);

        startBtn.setOnAction(e -> timeline.play());
        stopBtn.setOnAction(e -> timeline.pause());

        saveButton.setOnAction(e -> {String text = String.format("Sparad: %s %s, %s, %s",
                firstNameField.getText(),
                lastNameField.getText(),
                phoneField.getText(),
                addressField.getText()
        );

            if (!memberArea.getText().isEmpty())
                memberArea.appendText("\n");

            memberArea.appendText(text);

            firstNameField.clear();
            lastNameField.clear();
            phoneField.clear();
            addressField.clear();
        });

        VBox root = new VBox(15);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(form, timerLabel, startBtn, stopBtn,memberArea , new Label("sparade medlemmar"));

        Scene scene = new Scene(root, 450, 450);
        stage.setTitle("Medlemsformulär + Tidtagare");
        stage.setScene(scene);
        stage.show();

    }

        private String formatTime(int totalSec) {
            int hours = totalSec / 3600;
            int minutes = (totalSec % 3600) / 60;
            int sec = totalSec % 60;

            return String.format("%02d:%02d:%02d", hours, minutes, sec);
        }

        public static void main(String[] args){
            launch(args);
        }


    }