import java.util.*;
public class fibo{
    static Scanner sc = new Scanner(System.in);

    public static void main(String[]args){
        ArrayList<Integer> list = new ArrayList<>();
        System.out.print("Enter number A:");
        int a = sc.nextInt();
         System.out.print("Enter number A:");
         int b = sc.nextInt();

        int c = Add(a, b);
        int n = 8;

        list.add(0);
        list.add(1);
        int n1 = 0;
        int n2 = 1;
        for(int i = 0; i<n-2;i++){
            int n3 = n1+n2;
            list.add(n3);

            n1 = n2; 
            n2 = n3;

        }

        System.out.println(list);
        System.out.println(c);
    }


    public static int Add(int a, int b){
        return a+b;
    }
}