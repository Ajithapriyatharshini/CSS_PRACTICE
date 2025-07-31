public class palin{
    public static void main(String[] args){
        long mul = 1l;
        for(int i =999; i>=100; i--){
            for(int j =i;j>=100;j-- ){
                 mul = i * j;

                if(isPalindrome(mul)){
                    return;
                }
                else mul =1; 
            }
        }
        System.out.println(mul);

      
    }

  

    public static boolean isPalindrome(long mul){

        long copy = mul;
        long rev = 0;

        while(copy >0){
            long last = copy % 10;

            rev *= 10 + last;
            copy = copy /10;
        }

        return (rev == mul)?true:false;



    }
}
