import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class UsingPath {
    public static void main(String[] args) {
        try{
            Path path = Path.of("student.txt");
            Files.writeString(path, "Hello\nEveryone");
            System.out.println("Written successfully");
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
