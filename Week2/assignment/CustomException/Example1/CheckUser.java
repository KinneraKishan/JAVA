package com.tcs.Week2.assignment.CustomException.Example1;

public class CheckUser{
   public boolean  Validate(String user,String pass) throws LoginException {
       if(user.equals("Admin") && pass.equals("Admin123")){
          return true;
       }
       else{
           LoginException le =new LoginException("Invalid Credentials");
           throw  le;
       }
    }
}
