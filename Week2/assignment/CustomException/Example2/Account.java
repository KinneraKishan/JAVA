package com.tcs.Week2.assignment.CustomException.Example2;

public class Account implements  Comparable<Account>{
    private int accno;
    private  String aname;
    private double balance;
    private int userid;

    public Account(int accno, String aname, double balance, int userid) {
        this.accno = accno;
        this.aname = aname;
        this.balance = balance;
        this.userid = userid;
    }

    public int getAccno() {
        return accno;
    }

    public void setAccno(int accno) {
        this.accno = accno;
    }

    public String getAname() {
        return aname;
    }

    public void setAname(String aname) {
        this.aname = aname;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public int getUserid() {
        return userid;
    }

    public void setUserid(int userid) {
        this.userid = userid;
    }

    @Override
    public int compareTo(Account account) {

            return this.accno - account.accno;


    }


}
