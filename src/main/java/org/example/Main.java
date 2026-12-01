package org.example;

import java.util.*;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
// predicate functional interface
        // integer
        Predicate<Integer> isEven = n -> n%2 ==0;
        System.out.println(isEven.test(10));
        System.out.println(isEven.test(11));

        // double
        Predicate<Double> eligible = percentage -> percentage>20;

        System.out.println(eligible.test(30.12));

        //cheack wheter no is greater thean 10 and even

        Predicate<Integer> p1 = n ->n >10;
        Predicate<Integer> p2 = n -> n%2 ==0;

        Predicate<Integer> abs = p1.and(p2);

        System.out.println(abs.test(20));
        System.out.println(abs.test(2));

        // for "OR" method
        Predicate<Integer> r1 = n ->n >10;
        Predicate<Integer> r2 = n -> n%2 ==0;

        Predicate<Integer> ans = p1.or(p2);

        System.out.println(ans.test(20));
        System.out.println(ans.test(2));


        //combining the predicate with the stream

        List<Integer> numbers = Arrays.asList(10 , 15  ,20 ,25, 30 , 35);

        Predicate<Integer> isevevn = n -> n%2 ==0 ;

        numbers.stream().filter(isevevn).forEach(System.out::println);

    }
}