package oops;

import java.util.ArrayList;
import java.util.List;

class Teacher{
    private String name;
    private String subject;

    public Teacher(String name, String subject){
        this.name=name;
        this.subject=subject;
    }
    public String getName(){
        return name;
    }
    public String getSubject(){
        return subject;
    }

}
class Student{
    private long studentId;
    private String name;

    public Student(long studentId, String name){
        this.studentId=studentId;
        this.name = name;
    }
    public long getStudentId(){
        return studentId;
    }
    public String getName(){
        return name;
    }
}
class Classroom{
    private String roomNo;

    private Teacher teacher;

    private List<Student> students;

    public Classroom(String roomNo){
        this.roomNo=roomNo;
        this.students=new ArrayList<>();
    }

    public void assignTeacher(Teacher teacher){
        this.teacher=teacher;
    }
    public void enrollStudents(Student student){
        students.add(student);
    }
    public void displayClassroom(){
        System.out.println(" -- Classroom Details -- ");
        System.out.println("Room Number : " + roomNo);

        if(teacher != null){
            System.out.println(" -- Teacher Details -- ");
            System.out.println("Teacher Name : " + teacher.getName());
            System.out.println("Subject : "+teacher.getSubject());
        }else{
            System.out.println("No Teacher Assigned!");
        }

        if(students.isEmpty()){
            System.out.println("No Students are Enrolled!");
        }else{
            System.out.println(" -- Students Details -- ");
            for(Student student : students){
                System.out.println("Student Id : "+student.getStudentId());
                System.out.println("Student Name : "+student.getName());
            }
        }
    }
}
class School{
    private static String schoolName = "Andhra Public School";

    private List<Classroom> classrooms;

    public School(){
        this.classrooms = new ArrayList<>();
    }
    public void addClassroom(String roomNo){
        Classroom classroom = new Classroom(roomNo);
        classrooms.add(classroom);
    }
    public Classroom getClassroom(int index){
        return classrooms.get(index);
    }

    public void displaySchool(){
        System.out.println(" ----- School Details ----- ");
        System.out.println("School Name : "+schoolName);
        System.out.println("Total Classrooms : "+classrooms.size());

        if(classrooms.isEmpty()){
            System.out.println("No Classrooms are there!");
        }else{
            for(Classroom classroom:classrooms){
                classroom.displayClassroom();
            }
        }
    }
}
public class StudentSystem {
    public static void main(String[] args) {
        
        Teacher t1 = new Teacher("Santhi", "English");
        Teacher t2 = new Teacher("Krishna","Maths");
        Teacher t3 = new Teacher("Siri", "Science");
    
        Student s1 = new Student(2400030001l, "Ram Charan");
        Student s2 = new Student(2400030002l, "Sumanth");
        Student s3 = new Student(2400030003l, "Yashwanth");
        Student s4 = new Student(2400030004l, "Siri");
        Student s5 = new Student(2400030005l, "Suresh");
        Student s6 = new Student(2400030006l, "Sai Deepthi");
        Student s7 = new Student(2400030007l, "Praneeth");
        Student s8 = new Student(2400030008l, "Rishi");
        Student s9 = new Student(2400030009l, "Pavan Rahul");
        Student s10 = new Student(2400030010l, "Ajay");
        
        School sc = new School();
        sc.addClassroom("101-A");
        sc.addClassroom("101-B");
        sc.addClassroom("102-B");

        Classroom c1 = sc.getClassroom(0);
        Classroom c2 = sc.getClassroom(1);
        Classroom c3 = sc.getClassroom(2);

        c1.assignTeacher(t1);
        c2.assignTeacher(t2);
        c3.assignTeacher(t3);

        c1.enrollStudents(s1);
        c1.enrollStudents(s2);
        c1.enrollStudents(s5);
        c1.enrollStudents(s8);
        c2.enrollStudents(s3);
        c2.enrollStudents(s4);
        c2.enrollStudents(s10);
        c3.enrollStudents(s9);
        c3.enrollStudents(s7);
        c3.enrollStudents(s6);

        sc.displaySchool();
    }
}
