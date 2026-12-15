package collections;

import java.util.ArrayList;
import java.util.List;

public class StudentList2 {
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();
    
        names.add("Suresh");
        names.add("Bittu");
        names.add("Yash");
        names.add("Charan");
        names.add("Mujju");
        names.add("Siri");
        names.add("Deepthi");
        names.add("Raju");
        names.add("Pavan");
        names.add("Karthik");

        System.out.println("Total Students : ");
        for(String name : names){
            System.out.println(name);
        }
        names.set(5, "Santhi");
        names.set(7,"Jaya");
        names.set(9,"Praneeth");

        System.out.println("Total Students After Upadting : ");
        for(String name : names){
            System.out.println(name);
        }
        if(names.contains("Suresh")){
            System.out.println("Found");
        }
    }
}
