import java.io.IOException;
import java.io.PrintWriter;

public class PrintWriterEx {
    public static void main(String[] args) {
        try(PrintWriter pw = new PrintWriter("student.txt")){
            pw.println("Name: Suresh");
            pw.println("Age: 21");
            pw.print("Course: ");
            pw.println("Java");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
