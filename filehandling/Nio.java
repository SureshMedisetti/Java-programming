import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Nio {
    public static void main(String[] args) {
        Path path = Path.of("data");
        try {
            Files.createDirectory(path);
            System.out.println("Directory created");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(path.toAbsolutePath());
    }
}
