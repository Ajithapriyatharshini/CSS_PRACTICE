interface simple{
    void play();
}

abstract class Mathlib implements simple{
    public abstract void run();
    static final float PI = 3.1415f;
    public static void main(String[] args){
        System.out.println("hi");
    }
}

public class Demo extends Mathlib{
    public static void main(String[] args){
        Mathlib s = new Demo();

        s.play();
        // Mathlib m = (Mathlib) s;
        s.run();

        

        System.out.println(Mathlib.PI);
    }
    public void run(){
        System.out.println("run");
    }
    public void play(){
        System.out.println("play");
    }
}