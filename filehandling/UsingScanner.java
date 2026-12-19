import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class UsingScanner {
    public static void main(String[] args) {
        try{
            File file = new File("sampledata.txt");
            Scanner sc = new Scanner(file);
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                System.out.println(line);
            }
            sc.close();
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
