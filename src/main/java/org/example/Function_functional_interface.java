package org.example;

 // "abstract" method is used for FUnction functional interface
// apply() , andThen() , compose() , one more is there

import java.util.function.Function;

public class Function_functional_interface {
    public static void main(String[] args) {
        Function<Integer , Integer> square = n -> n*n ;
        System.out.println(square.apply(230));

        // convert string into upper case

        Function<String , String > strO = str -> str.toUpperCase();
        System.out.println(strO.apply("hello"));


        // andthen()

        Function<Integer , Integer> mult = n -> n*2;
        Function<Integer , Integer> add = n -> n+10;

        Function<Integer , Integer> res = mult.andThen(add);

        System.out.println(res.apply(5));

        Function<Integer , Integer> multi = n -> n*2;
        Function<Integer , Integer> addition = n -> n+10;

        Function<Integer , Integer> result = multi.compose(addition);

        System.out.println(result.apply(5));
    }
}
