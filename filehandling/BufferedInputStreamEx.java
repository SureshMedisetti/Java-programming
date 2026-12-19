import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;


public class BufferedInputStreamEx {
    public static void main(String[] args) throws IOException{
        try(BufferedInputStream bin = new BufferedInputStream(new FileInputStream("file.txt"))){
            int ch;
            while((ch = bin.read()) != -1){
                System.out.print((char)ch);
            }
        }
    }
}
