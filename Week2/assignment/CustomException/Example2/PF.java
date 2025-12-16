package com.tcs.Week2.assignment.CustomException.Example2;

public class PF {

    private  int pfnum;
    private  double pfbal;

    public PF(int pfnum, double pfbal) {
        this.pfnum = pfnum;
        this.pfbal = pfbal;
    }

    public int getPfnum() {
        return pfnum;
    }

    public void setPfnum(int pfnum) {
        this.pfnum = pfnum;
    }

    public double getPfbal() {
        return pfbal;
    }

    public void setPfbal(double pfbal) {
        this.pfbal = pfbal;
    }
}
