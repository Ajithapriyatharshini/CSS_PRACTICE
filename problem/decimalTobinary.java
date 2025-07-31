public class decimalTobinary{
    public static void main(String [] args){
        int  n = 13;

        int[] binary = new int[36];
        int k =0;
        for(int i=0;n>0;i++,k++){
            binary[i] = n %2;
            n = n/2;
        }
        int count1 = 0;
        int count0 =0;

        for(int j = k-1;j>=0;j--){
            if(binary[j] == 1) count1++;
            else count0++;
            System.out.print(binary[j]+" ");
        }
        System.out.println();

        System.out.println("No Of 1s present : "+count1);

        
    }
}