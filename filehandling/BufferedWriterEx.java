import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriterEx {
    public static void main(String[] args) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("student.txt"))){
            bw.write("Name : Suresh");
            bw.newLine();
            bw.write("Age : 22");
            bw.newLine();
            bw.write("Course : Java");
            bw.newLine();

            System.out.println("Successful");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
