package com.tcs.Week2.assignment.CustomException;

import java.util.Arrays;
import java.util.List;

public class UppercaseProg {
    public static void main(String[] args) {
        List<String> ar= Arrays.asList("abc","xyz","pqr");

        ar.stream().map(x->x.toUpperCase()).forEach(System.out::println);
    }
}
