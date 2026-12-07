package Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import javafx.scene.image.Image;

/**
 * Saves and loads the images of products and categories.
 *
 * @author kevin
 */
public class ImageService {

    private static final Path ROOT = Path.of("images");
    private static final Path PLACEHOLDER = ROOT.resolve("system/Product.jpeg");

    /**
     * Copies the chosen image into images/{folder} and returns its relative
     * path.
     *
     * @param source the image file chosen by the user.
     * @param folder "products" or "categories".
     * @param name the file name without extension (barcode or category id).
     * @return the path to store in the database, for example
     * "products/123.png".
     * @throws IOException if the file cannot be copied.
     */
    private String save(File source, String folder, String name) throws IOException {
        String fileName = source.getName();
        String extension = fileName.substring(fileName.lastIndexOf('.'));

        Files.createDirectories(ROOT.resolve(folder));
        Files.copy(source.toPath(), ROOT.resolve(folder).resolve(name + extension),
                StandardCopyOption.REPLACE_EXISTING);

        return folder + "/" + name + extension;
    }

    /**
     * Loads an image, or the placeholder if the path is empty or the file does
     * not exist.
     *
     * @param relativePath the path stored in the database, can be null.
     * @param size the width and height of the image.
     * @return the image to show.
     */
    public Image load(String relativePath, double size) {
        Path file = PLACEHOLDER;

        if (relativePath != null && Files.exists(ROOT.resolve(relativePath))) {
            file = ROOT.resolve(relativePath);
        }

        return new Image(file.toUri().toString(), size, size, true, true);
    }
    
    public String saveProductImage(File source, String barcode) throws IOException {
        String uniqueName = barcode + "_" + System.currentTimeMillis();
        return save(source, "products", uniqueName);
    }

    public String saveCategoryImage(File source, String categoryId) throws IOException {
        return save(source, "categories", categoryId);
    }
}
