package org.example.miniHackathon;

import java.util.*;
import java.util.function.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println(id + " " + name + " " + salary);
    }
}

public class employeeManagementSystem {

    public static void main(String[] args) {

        // 1. Store employee records
        List<Employee> employees = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the details of the employee ");
        int t =1;
        while(t != 2){
            System.out.println("enter 1 for new entry");
            System.out.println("enter 2 for exit ");
            t =sc.nextInt();
            if(t == 2){
                break;
            }
            else{
                System.out.println("enter the id ");
                int id = sc.nextInt();
                System.out.println("enter the age ");
                int age = sc.nextInt();
                sc.nextLine();
                System.out.println("eneter the name ");
                String str = sc.next();
                employees.add(new Employee(id , str , age ));
            }
        }

        // added default for faster execution


        employees.add(new Employee(1, "Yash", 50000));
        employees.add(new Employee(2, "harsh", 35000));
        employees.add(new Employee(3, "vransh", 45000));
        employees.add(new Employee(4, "Vinayak", 30000));

        // 2. Predicate: Filter salary which are greater tham 40000
        System.out.println("");
        System.out.println("Displaying the predicate functions answer");
        System.out.println("");
        Predicate<Employee> Salary = emp -> emp.salary > 40000;

        System.out.println("Employees with salary > 40000:");

        employees.stream()
                .filter(Salary)
                .forEach(System.out::println);



        // 3. Function: Convert names into uppercase


        System.out.println("");
        System.out.println("Displaying the function part of the answer");
        System.out.println("");
        Function<Employee, String> nameToUpper =
                emp -> emp.name.toUpperCase();

        System.out.println("Uppercase Employee Names:");

        employees.stream()
                .map(nameToUpper)
                .forEach(System.out::println);
        System.out.println("");



        // 4. Consumer: Display employee details of the employe

        System.out.println("");
        System.out.println("displaying the consumer part of the answer");
        System.out.println("");
        Consumer<Employee> EmpDetails = emp -> emp.display();

        System.out.println("Employee Details:");

        employees.forEach(EmpDetails);
        System.out.println("");
        System.out.println("displaying the supplier  part of the answer");
        System.out.println("");


        // 5. Supplier: Supply default employee when no such name is their
        Supplier<String> defalutName= () -> "Default Employee";

        System.out.println("Default Employee Name:");
        System.out.println(defalutName.get());



        // 6. Method Reference: (which uses :: to disaplay ) Display all employee names of the
        System.out.println("");
        System.out.println("All Employee Names:");
        System.out.println("");
        Function<Employee, String> nameOnly =
                emp -> emp.name;
        employees.stream()
                .map(nameOnly)
                .forEach(System.out::println);
    }
}
