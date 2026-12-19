import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class DataOutputStreamEx {
    public static void main(String[] args) throws IOException {
        try(DataOutputStream dout = new DataOutputStream(new BufferedOutputStream(new FileOutputStream("file.txt")))){
            dout.writeInt(97);
            dout.writeDouble(75.78);
        }
    }
}
