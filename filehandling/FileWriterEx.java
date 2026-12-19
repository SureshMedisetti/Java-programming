import java.io.FileWriter;
import java.io.IOException;

public class FileWriterEx {
    public static void main(String[] args) {
        try{
            FileWriter fw = new FileWriter("student.txt",true);
            fw.write("\nWelcome to Java\n");
            fw.write("Bye");
            fw.close();
            System.err.println("Data written succesfully");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
