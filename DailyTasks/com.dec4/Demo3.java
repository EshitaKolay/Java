package com.dec4;

class Payments {

    void dopayment() {
        System.out.println("Online payment");
    }
}

class Gpay1 extends Payments {

    void dopayment() {
        System.out.println("Payment by GPay");
    }
}

class PhonePay1 extends Payments {

    void dopayment() {
        System.out.println("Payment by PhonePay");
    }
}

public class Demo3 {

    public static void main(String[] args) {

        Payments d = new Payments();
        d.dopayment();

        Payments a1, a2;

        a1 = new Gpay1();
        a1.dopayment();

        a2 = new PhonePay1();
        a2.dopayment();
    }
}
