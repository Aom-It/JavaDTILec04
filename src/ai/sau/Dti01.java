package ai.sau;

public class Dti01 {
    //static member
    public static int dataA = 10;

    public int dataB = 20;

    //static method member
    public static void showI() {
        System.out.println(111);
    }

    public void showIIII() {
        System.out.println(444);
    }

    public void showII() {
        System.out.println(222);
        showI(); showIII(); showII();
        System.out.println(dataB);
        System.out.println(dataA);
    }

    public static void showIII() {
        System.out.println(333);
        showI();
        System.out.println(dataA);
        //showII();
        //System.out.println(dataB);
    }
}
