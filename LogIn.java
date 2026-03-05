import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
public class LogIn extends Application {
    @Override
    public void start(Stage stage){
        Label heading=new Label("Log in Window");
        heading.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        
        TextField username=new TextField();
        username.setPromptText("Enter username");
        
        PasswordField password=new PasswordField();
        password.setPromptText("Enter password");
        
        Button login=new Button("Log in");
        login.setPrefWidth(200);
        login.setPrefHeight(35);

        Label msg=new Label();
        login.setOnAction(e->{
            msg.setText("Succeffylly logged in");
        });
        VBox root=new VBox();
        root.setSpacing(15);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 20;");

        root.getChildren().addAll(heading, username, password, login, msg);
        
        Scene scene=new Scene(root,400,300);

        
        stage.setScene(scene);
        stage.setTitle("Log in Window");
        stage.centerOnScreen();
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
