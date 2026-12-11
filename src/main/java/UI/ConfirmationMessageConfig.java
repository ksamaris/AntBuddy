package UI;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 *
 * @author kevin
 */
public class ConfirmationMessageConfig {

    public static boolean show(String title,
            String message,
            String confirmText,
            String cancelText
    ) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                ConfirmationMessageConfig.class.getResource(
                        "/fxml/ConfirmationMessage.fxml"
                )
        );

        Parent root = loader.load();

        ConfirmationMessageController controller =
                loader.getController();

        controller.setMessage(title, message);
        controller.setButtonTexts(confirmText, cancelText);

        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle(title);
        stage.setResizable(false);
        stage.setScene(new Scene(root));

        stage.showAndWait();

        return controller.isConfirmed();
    }
}
