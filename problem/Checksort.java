public class Checksort{

    public static void main(String[] arge){
        int[] arr = {1,2,8 ,3, 4, 5,6 };

        for(int i =0;i<arr.length-1;i++){
            if(arr[i] > arr[i+1]){
                System.out.println("false");
                return;
            }
        }

        System.out.println("true");
    }
}