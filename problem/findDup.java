import java.util.*;
public class findDup{
    public static void main(String[]args){
        int[] nums = {1,2,2,3,4,0};
        int max = Integer.MIN_VALUE;
         System.out.println(Arrays.toString(nums));
        for(int i : nums){
            max  = Math.max(max, i);
        }
        int[] hash = new int[max+1];


        for(int i=0; i<nums.length;i++){
            System.out.print(i+"  ");

            hash[nums[i]]++;

        }
        System.out.println();
       
        System.out.println(Arrays.toString(hash));


        for(int i =0;i<hash.length;i++){
            if(hash[i] >1){
                System.out.println("false");
                return;
            }
            
        }

        System.out.println("true");
    }
}