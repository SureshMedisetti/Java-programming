package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class StudentList {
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

        System.out.println("Total Students :");
        for(String name : names){
            System.out.println(name);
        }
        Iterator<String> it = names.iterator();
        String hit ="Raju";
        while(it.hasNext()){
            String target = it.next();
            if(target.equals(hit)){
                it.remove();
            }
        }
        System.out.println("Total Students After Removing :");
        for(String name : names){
            System.out.println(name);
        }
    }
}
