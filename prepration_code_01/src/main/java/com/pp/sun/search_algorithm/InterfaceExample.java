package com.pp.sun.search_algorithm;


interface RBI {
    static void getInterest() {
        System.out.println("RBI Intreset  is : 6.0%");
    }

    void currencyRate();

    default void getAmount() {
        System.out.println("RBI Amount: 20 rupees");
    }
}


interface WB {
    static void getInterest() {
        System.out.println("WB Intreset  is : 10.0%");
    }

    void currencyRate();

    default void getAmount() {
        System.out.println("WB Amount: 20$");
    }
}

class HDFC implements RBI, WB {

    @Override
    public void currencyRate() {
        System.out.println("rate : 3.7%");
    }

    @Override
    public void getAmount() {
        RBI.super.getAmount();
    }

//    @Override
//    public void getAmount() {
//        System.out.println("WB Amount: 20 rupess");
//    }
}

public class InterfaceExample {
    public static void main(String[] args) {
//        System.out.println("================RBI=====================");
//
//        RBI rbi = new HDFC();
//        rbi.currencyRate();
//        RBI.super.getAmount();
//        RBI.getInterest();
//        System.out.println("================WB=====================");
//        WB wb = new HDFC();
//        wb.currencyRate();
////        WB.getAmount();
//        WB.getInterest();

        String s1 = new String("Java");
        String s2 = new String("Java");
        String s3 = "Java";

        System.out.println(s1 == s2);      // false
        System.out.println(s1.equals(s2)); // true

        System.out.println(s1 == s3);      // false
        System.out.println(s1.equals(s3)); // true

        System.out.println(s2 == s3);      // false
        System.out.println(s2.equals(s3)); // true

    }
}


