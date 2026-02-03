package ai.sau;

public class Dti02 {
    public static void met1(){
        Dti01.showI();
        Dti01.showIII();
        System.out.println(Dti01.dataA);

        Dti01 obA = new Dti01();
        obA.showI();
        obA.showII();
        obA.showIII();
        obA.showIIII();
    }

    public void met2(){
        Dti01.showI();
        Dti01.showIII();
        System.out.println(Dti01.dataA);
    }
}
