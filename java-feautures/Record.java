record Student(int id, String name){
}

public class Record {
    public static void main(String[] args) {
        Student s1 = new Student(10001, "Suresh");
        Student s2 = new Student(10002, "Deepthi");

        System.out.println(s1.name());
        System.out.println(s2.name());

        System.out.println(s1);
        System.out.println(s2);
    }
}
