package filehandling;

import java.io.File;
import java.io.IOException;

public class CreateFile {
    public static void main(String[] args) throws IOException  {
        File file = new File("student.txt");

        if(file.createNewFile()){
            System.out.println("File created succesfully");
        }else{
            System.out.println("failed");
        }
        System.out.println("File name: " + file.getName());

        System.out.println("File path: " + file.getAbsolutePath());

        System.out.println("Exists: " + file.exists());

        System.out.println("Readable: " + file.canRead());

        System.out.println("Writable: " + file.canWrite());

        System.out.println("Is file: " + file.isFile());

        System.out.println("Is directory: " + file.isDirectory());

        System.out.println("File size: " + file.length() + " bytes");
    }
}
