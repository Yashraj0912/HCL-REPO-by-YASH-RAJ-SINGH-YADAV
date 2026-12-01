package org.example;


//abstract method is get()

import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDate;
import java.util.Random;
import java.util.function.Supplier;

public class Supplier_Functional_Inteface {
    public static void main(String[] args) {
        Supplier<Integer> randomnumber  = () -> new Random().nextInt(100);

        System.out.println(randomnumber.get());



        //current adte and time

        Supplier<LocalDateTime> s = () -> LocalDateTime.now();
        System.out.println(s.get());
        LocalDateTime lt = LocalDateTime.now();
        System.out.println(lt);

        // method reference of println by using

    }
}
