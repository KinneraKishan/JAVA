package com.tcs.Week2.assignment.CustomException.Example2;

import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        TreeMap<Account,PF> tm=new TreeMap<>();
        tm.put(new Account(100,"abc",10000.00,1),new PF(11,20000.0));
        tm.put(new Account(101,"agc",20000.00,4),new PF(44,60000.0));
        tm.put(new Account(105,"bbc",14000.00,2),new PF(22,30000.0));
        tm.put(new Account(103,"tbc",13000.00,5),new PF(55,20000.0));
        tm.put(new Account(104,"dbc",17000.00,3),new PF(33,50000.0));
        System.out.println("Sorting based on Account Number");
        for(Map.Entry<Account,PF> entry:tm.entrySet()){
            System.out.println(entry.getKey().getAccno()+" "+entry.getValue().getPfnum()+" "+entry.getValue().getPfbal());
        }




        TreeMap<Account,PF> tm1=new TreeMap<>((a,b)->{
            return a.getUserid()-b.getUserid();
        });
        tm1.put(new Account(100,"abc",10000.00,1),new PF(11,20000.0));
        tm1.put(new Account(101,"agc",20000.00,4),new PF(44,60000.0));
        tm1.put(new Account(105,"bbc",14000.00,2),new PF(22,30000.0));
        tm1.put(new Account(103,"tbc",13000.00,5),new PF(55,20000.0));
        tm1.put(new Account(104,"dbc",17000.00,3),new PF(33,50000.0));

        System.out.println("Sorting based on User ID");
        for(Map.Entry<Account,PF> entry:tm1.entrySet()){
            System.out.println(entry.getKey().getUserid()+" "+entry.getValue().getPfnum()+" "+entry.getValue().getPfbal());
        }
    }
}
