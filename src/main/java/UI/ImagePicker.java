package UI;

import Service.ImageService;
import java.io.File;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Window;

/**
 * Lets the user choose an image and shows a preview of it.
 * Reusable in any form that has an image (products, categories).
 *
 * @author kevin
 */
public class ImagePicker {

    private static final double SIZE = 200;

    private final ImageService imageService = new ImageService();
    private final ImageView preview;
    private File selected;

    public ImagePicker(ImageView preview, String defaultImage) {
        this.preview = preview;
        preview.setImage(imageService.load(defaultImage, SIZE));
    }

    /**
     * Opens the file chooser and shows the chosen image in the preview.
     */
    public void chooseImage(Window owner) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose image");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));

        File file = chooser.showOpenDialog(owner);

        if (file != null) {
            selected = file;
            preview.setImage(new Image(file.toURI().toString(), SIZE, SIZE, true, true));
        }
    }

    /**
     * Shows the image already stored for an item (used when editing).
     */
    public void showExisting(String relativePath) {
        preview.setImage(imageService.load(relativePath, SIZE));
    }

    /**
     * @return the file chosen by the user, or null if none was chosen.
     */
    public File getSelected() {
        return selected;
    }
}
