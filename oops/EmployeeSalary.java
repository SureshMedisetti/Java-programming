package oops;

import java.util.Arrays;
import java.util.List;

abstract class Employee{
    int id;
    String name;

    Employee(int id, String name){
        this.id = id;
        this.name = name;
    }
    abstract double calculateSalary();

    public void displayDetails(){
        System.out.println("Employee Id : "+id);
        System.out.println("Employee Name : "+name);
        System.out.println("Employee Salary : "+calculateSalary());
    }
}
class FullTimeEmployee extends Employee{
    double baseSalary;
    double bonus;
    
    FullTimeEmployee(int id, String name, double baseSalary, double bonus){
        super(id, name);
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }
    @Override
    double calculateSalary(){
        return baseSalary + bonus;
    }
}
class PartTimeEmployee extends Employee{
    double hourlyRate;
    int hours;

    PartTimeEmployee(int id, String name, double hourlyRate, int hours){
        super(id,name);
        this.hourlyRate = hourlyRate;
        this.hours = hours;
    }

    @Override
    double calculateSalary(){
        return hours*hourlyRate;
    }
}
class Intern extends Employee{
    double stipend;

    Intern(int id, String name, double stipend){
        super(id,name);
        this.stipend = stipend;
    }

    @Override
    double calculateSalary(){
        return stipend;
    }
}
public class EmployeeSalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new FullTimeEmployee(101, "Raj Kumar", 70000, 25000),
            new PartTimeEmployee(201, "Raj Kumar", 1000, 30),
            new FullTimeEmployee(102, "Raj Kumar", 70000, 25000),
            new FullTimeEmployee(103, "Raj Kumar", 70000, 25000),
            new PartTimeEmployee(202, "Raj Kumar", 1200, 25),
            new FullTimeEmployee(104, "Raj Kumar", 70000, 25000),
            new Intern(301, "Raj Kumar", 18000)
        );

        employees.forEach(employee -> employee.displayDetails());
    }
}
