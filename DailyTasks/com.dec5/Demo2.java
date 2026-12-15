
package com.dec5;

import java.util.Scanner;

// Custom Exception 1
class SalaryException extends Exception {
    SalaryException(String msg) {
        super(msg);
    }
}

// Custom Exception 2
class InvalidSalary extends Exception {
    InvalidSalary(String msg) {
        super(msg);
    }
}

// Employee class
class Employee {
    int eid;
    String ename;
    String designation;
    double salary;

    Employee(int eid, String ename, String designation, double salary) {
        this.eid = eid;
        this.ename = ename;
        this.designation = designation;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee ID: " + eid);
        System.out.println("Employee Name: " + ename);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);
    }

    void checkSalary() throws SalaryException, InvalidSalary {

        if (salary < 0) {
            throw new InvalidSalary("Invalid salary amount!");
        }
        else if (salary < 15000) {
            throw new SalaryException(
                "Salary amount should not be less than 15000!"
            );
        }
        else {
            System.out.println("Valid Salary");
        }
    }
}

public class Demo2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Employee e = new Employee(id, name, designation, salary);

        e.display();

        try {
            e.checkSalary();
        }
        catch (InvalidSalary ex) {
            System.out.println(ex.getMessage());
        }
        catch (SalaryException ex) {
            System.out.println(ex.getMessage());
        }

        sc.close();
    }
}
