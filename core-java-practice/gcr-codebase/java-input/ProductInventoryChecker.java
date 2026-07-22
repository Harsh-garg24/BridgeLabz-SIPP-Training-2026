import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Reads product-quantity records and prints products with zero stock. */
public class ProductInventoryChecker {
    public static void main(String[] args) {
        try {
            for (String line : Files.readAllLines(Path.of("inventory.txt"))) {
                String[] product = line.split("-", 2);
                if (product.length == 2 && Integer.parseInt(product[1].trim()) == 0) {
                    System.out.println(product[0].trim() + " is out of stock");
                }
            }
        } catch (IOException | NumberFormatException exception) {
            System.out.println("Unable to process inventory file.");
        }
    }
}
