package week3Syntechxhub;

import java.util.*;

//Abstract Class
abstract class Employee {
 protected int empId;
 protected String empName;

 // Constructor
 public Employee(int empId, String empName) {
     this.empId = empId;
     this.empName = empName;
 }

 // Abstract Methods
 abstract void inputDetail();
 abstract double calculateSalary();

 // Display Method
 public void displayInfo() {
     System.out.println("\n----------- Employee Detail -----------");
     System.out.println("Employee ID   : " + empId);
     System.out.println("Employee Name : " + empName);
 }
}

//Permanent Employee Class
class PermanentEmployee extends Employee {
 private double basicSalary, allowance;

 public PermanentEmployee(int empId, String empName) {
     super(empId, empName);
 }

 @Override
 public void inputDetail() {
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter Basic Salary : ");
     basicSalary = sc.nextDouble();
     System.out.print("Enter Allowance    : ");
     allowance = sc.nextDouble();
 }

 @Override
 public double calculateSalary() {
     return basicSalary + allowance;
 }
}

//Visiting Employee Class
class VisitingEmployee extends Employee {
 private int workedHours;
 private double hourlyRate;

 public VisitingEmployee(int empId, String empName) {
     super(empId, empName);
 }

 @Override
 public void inputDetail() {
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter Hourly Rate  : ");
     hourlyRate = sc.nextDouble();
     System.out.print("Enter Worked Hours : ");
     workedHours = sc.nextInt();
 }

 @Override
 public double calculateSalary() {
     return workedHours * hourlyRate;
 }
}

//Main Class
public class EmployeeEx {
 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);
     char op = 'y';   // FIXED: initialized

     do {
         System.out.println("\nSelect Employee Type");
         System.out.println("1. Permanent Employee");
         System.out.println("2. Visiting Employee");
         System.out.print("Enter your choice: ");
         int choice = sc.nextInt();

         Employee emp = null;

         switch (choice) {

             case 1:
                 System.out.print("Enter Employee ID   : ");
                 int id1 = sc.nextInt();
                 System.out.print("Enter Employee Name : ");
                 String name1 = sc.next();
                 emp = new PermanentEmployee(id1, name1);
                 break;

             case 2:
                 System.out.print("Enter Employee ID   : ");
                 int id2 = sc.nextInt();
                 System.out.print("Enter Employee Name : ");
                 String name2 = sc.next();
                 emp = new VisitingEmployee(id2, name2);
                 break;

             default:
                 System.out.println("Invalid choice!");
                 continue;
         }

         emp.inputDetail();
         double salary = emp.calculateSalary();
         emp.displayInfo();
         System.out.println("Calculated Salary : " + salary);

         System.out.print("\nDo you want to continue (y/n): ");
         op = sc.next().charAt(0);

     } while (op == 'y' || op == 'Y');

     sc.close();
 }
}