import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import java.util.Random;

public class ButtonGame extends Application {
    private int score = 0;

    private void scrambleButtons(Random random, Button[] buttons) {
        for (Button button : buttons) {
            button.setLayoutX(random.nextInt(501));
            button.setLayoutY(random.nextInt(401));
        }
    }

    @Override
    public void start(final Stage stage) {
        BorderPane root = new BorderPane();

        Label scoreLabel = new Label("Score: 0");
        root.setTop(scoreLabel);

        Button exitButton = new Button("Exit");
        exitButton.setOnAction(event -> stage.close());
        root.setBottom(exitButton);

        Pane centerPane = new Pane();
        root.setCenter(centerPane);

        Random random = new Random();
        Button[] buttons = new Button[9];

        for (int i = 0; i < buttons.length; i++) {
            if (i == 0) {
                buttons[i] = new Button("Click me!");
            } else {
                buttons[i] = new Button("Click me?");
            }

            Button currentButton = buttons[i];

            currentButton.setOnAction(event -> {
                if (currentButton.getText().equals("Click me!")) {
                    score++;
                } else {
                    score--;
                }

                scoreLabel.setText("Score: " + score);
                scrambleButtons(random, buttons);
                exitButton.requestFocus();
            });

            centerPane.getChildren().add(currentButton);
        }

        scrambleButtons(random, buttons);

        Scene scene = new Scene(root, 600, 500);
        stage.setTitle("ButtonGame");
        stage.setScene(scene);
        stage.show();

        exitButton.requestFocus();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}
