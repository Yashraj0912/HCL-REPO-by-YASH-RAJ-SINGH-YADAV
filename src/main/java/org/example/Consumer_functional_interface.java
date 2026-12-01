package org.example;


// abstract method accept()
// andThen()  execute one consumer after anothe r


import java.util.function.Consumer;
class student{
    String name ;
    int Age ;

    student(String str , int age ){
        this.name = str;
        this.Age = age;
    }

}
public class Consumer_functional_interface {
    public static void main(String[] args) {
        Consumer<student> display = s ->{
            System.out.println("Name :" + s.name);
            System.out.println("Age :" + s.Age);
        };

        student s = new student("Amit" , 22);
        display.accept(s);


        Consumer<String> c1 = str->{
            System.out.println("hello yash ");
        };

       // Consumer<String> c2 = str
    }
}
