package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

//abstract method is apply()

public class Function_functioanl_interface {
    static int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {
        Function<String , Integer> covert = Integer::parseInt;
        System.out.println(covert.apply("90"));

        //user define static method
        Function<Integer, Integer> f = Function_functioanl_interface::square;

        System.out.println(f.apply(5));

        // sort stirng

        List<String> name  = Arrays.asList("yash " , "harsh" ,"vransh");

        name.sort(String::compareToIgnoreCase);
        System.out.println(name);
    }
}
