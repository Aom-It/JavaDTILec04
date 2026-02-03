package net.dti.sau;

public class testA {
    public int AA = 10;

    public testA(){
        System.out.println(111);
    }

    public testA(int data1){
        System.out.println(data1);
        this(100.55);
    }

    public testA(double data2){
        this();
        System.out.println(data2);
    }
}
