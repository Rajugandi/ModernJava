package com.modernjava.var;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class VarTypeExample {


    //var in the class properties are not allowed.
    //private var x = "abc";



    public static void main(String[] args) {


        var names = List.of("raju", "ravi");
        System.out.println("names = " + names);

        var map = Map.ofEntries(
                Map.entry("a", List.of("raju", "ravi")),
                Map.entry("b", List.of("rajesh", "ramesh"))
        );

        map.forEach((k, v) -> System.out.println( "k : " + k + " = " + v));

    }

    static String transform(String name) { // var in the function argument is not allowed

        return name.toUpperCase();

    }

}

