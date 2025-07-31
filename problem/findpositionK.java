public class findpositionK{
    public static void main(String[]args){
        int[] nums ={1,2,3,4,5,6};//4,5,6,1,2,3 \\ 6,5,4,3,2,1// 6,5,4,1,2,3// 4,5,6,1,2,3

        int k =87;

        for(int i=0;i<nums.length;i++){
            if(nums[i] == k){
                System.out.println(i);
                return;
            }
        }

        System.out.println(-1);
    }
}