import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class DataInputStreamEx {
    public static void main(String[] args) throws IOException {
        try(DataInputStream din = new DataInputStream(new BufferedInputStream(new FileInputStream("file.txt")))){
            int id = din.readInt();
            double num = din.readDouble();

            System.out.println(id);
            System.out.println(num);
        }
    }
}
