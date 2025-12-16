package com.tcs.Week2.assignment.CustomException.Example1;

public class Main {
    public static void main(String[] args) {
        CheckUser obj=new CheckUser();
        try{
           obj.Validate("Adin","Admin123");
            System.out.println("Login Successfull");
        }
        catch(LoginException e){
            System.out.println("Null values are not allowed");
        }
    }
}
