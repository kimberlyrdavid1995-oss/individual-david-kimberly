package com.joysistvi.day2.discussion.s03.discussion;

public class Variable {
    private static String LastName;

    public static void main(String[] args) {
      Boolean isActive = false;
              char letter = 'A';
        byte num = 100;

        short num2 =200;
        int num3 =10_000_000;
        long num4 = 10_000_0000000l;
        float price = 10.56789F;
        double price2 = 69.4958764957694;
        String firstName = "Kimberly";
        String lastname = " David";

        System.out.println(isActive);

        // Expected Output: David, Kimberly R.
        String middleInitial="R";
        System.out.println("Full Name: " + lastname + ", " + firstName + " " + middleInitial + ".");

        //concatenation(+) -> is the process of joining two or more strings together




     }
}
