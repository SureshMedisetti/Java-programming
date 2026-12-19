import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class BufferedOutputStreamEx {
    public static void main(String[] args) throws IOException{
        String text = "Hello Everyone";
        try(BufferedOutputStream bout = new BufferedOutputStream(new FileOutputStream("file.txt"))){
            bout.write(text.getBytes(StandardCharsets.UTF_8));
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
