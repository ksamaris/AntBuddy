package UI;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class ConfirmationMessageController {

    @FXML
    private Label lblTitlteMessageConfirm;

    @FXML
    private Label lblMessajeConfirm;

    @FXML
    private Button btnActionConfirm;

    @FXML
    private Button btnActionCancel;

    private boolean confirmed = false;

    @FXML
    public void initialize() {

        btnActionConfirm.setOnAction(event -> {
            confirmed = true;
            closeWindow();
        });

        btnActionCancel.setOnAction(event -> {
            confirmed = false;
            closeWindow();
        });
    }

    public void setMessage(String title, String message) {
        lblTitlteMessageConfirm.setText(title);
        lblMessajeConfirm.setText(message);
    }

    public void setButtonTexts(String confirmText, String cancelText) {
        btnActionConfirm.setText(confirmText);
        btnActionCancel.setText(cancelText);
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    private void closeWindow() {
        Stage stage = (Stage) btnActionConfirm.getScene().getWindow();
        stage.close();
    }
}