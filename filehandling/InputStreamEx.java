import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class InputStreamEx{
    public static void main(String[] args) throws IOException {
        try(FileOutputStream fos = new FileOutputStream("file.txt")){
            fos.write("Hello Java".getBytes(java.nio.charset.StandardCharsets.UTF_8));
        }

        try(InputStream is = new FileInputStream("file.txt")){
            int data;
            while((data = is.read()) != -1){
                System.out.print((char)data);
            }
        }
    }
}