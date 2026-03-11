import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.scene.paint.Color;

public class LoginGUI extends Application {

    private TextField userField;
    private PasswordField passField;
    private TextField dayField;

  
    public LoginGUI() {
    }

    @Override
    public void start(Stage stage) {

        stage.setTitle("Library Login");
        stage.setWidth(350);
        stage.setHeight(220);
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: blue;");
        userField = new TextField();
        passField = new PasswordField();
        dayField = new TextField();

        Button loginBtn = new Button("Login");

        GridPane panel = new GridPane();
        panel.setPadding(new Insets(20));
        panel.setHgap(10);
        panel.setVgap(10);

        panel.add(new Label("Username:"), 0, 0);
        panel.add(userField, 1, 0);

        panel.add(new Label("Password:"), 0, 1);
        panel.add(passField, 1, 1);

        panel.add(new Label("Today's date:"), 0, 2);
        panel.add(dayField, 1, 2);

        panel.add(new Label(), 0, 3);
        panel.add(loginBtn, 1, 3);

        loginBtn.setOnAction(e -> login());

        stage.setScene(new Scene(panel));
        stage.show();
    }


    private void login() {
        try {
            String username = userField.getText();
            String password = passField.getText();
            int day = Integer.parseInt(dayField.getText());

            Member member = MemberFileManager.authenticate(username, password);

            Stage currentStage =
                    (Stage) userField.getScene().getWindow();

            if (
                (username.equals("Genti") && password.equals("genti123")) ||
                (username.equals("Bjorni") && password.equals("bjorni123")) ||
                (username.equals("Henea") && password.equals("henea123"))
            ) {
                try {
                    new AdminLibraryGUI(day).start(new Stage());
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                currentStage.close();

            } else if (member != null) {

                int daysLeft = member.getMembershipEnd() - day;

                if (daysLeft < 0) {
                    showError("Membership Expired. Contact the admin.");
                } else {
                    try {
                        new MemberLibraryGUI(member, day).start(new Stage());
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                    currentStage.close();
                }

            } else {
                showError("Invalid username or password");
            }

        } catch (Exception e) {
            showError("Invalid input");
        }
    }


    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        alert.showAndWait();
    }
}
