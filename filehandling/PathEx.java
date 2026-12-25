import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

public class PathEx {
    public static void main(String[] args) {
        Path path = Path.of("file.txt");

        System.out.println(path);
        System.out.println(path.getFileName());
        System.out.println(path.toAbsolutePath());

        Path data = Path.of("data");
        Path file = data.resolve("file.txt");

        System.out.println(file);

        File file1 = new File("sample.txt");
        try {
            file1.createNewFile();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
