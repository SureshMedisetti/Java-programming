import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class UsingNio {
    public static void main(String[] args) {
        try{
            Path path = Path.of("sampledata.txt");
            String content = Files.readString(path);

            List<String> lines = Files.readAllLines(path);
            System.out.println(content);

            for(String line : lines){
                System.out.println(line);
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
