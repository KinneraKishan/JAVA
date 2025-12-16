package com.tcs.Week2.assignment.CustomException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CharCount {
    public static void main(String[] args) {
        String str="KishanKinnera";
        String st[]=str.split("");

      Map<String, Long> m=  Arrays.stream(st).collect(Collectors.groupingBy(x->x,Collectors.counting()));
        System.out.println(m);

    }
}
