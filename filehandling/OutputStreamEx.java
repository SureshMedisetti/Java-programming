import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class OutputStreamEx {
    public static void main(String[] args) throws IOException {
        try(OutputStream os = new FileOutputStream("file.txt")){
            byte[] b = {65,66,67,68,69,70};
            os.write(b);
            os.flush();

            for(int i=71;i<76;i++){
                os.write(i);
            }
        }
        System.out.println("Data written succesfully");
    }
}
