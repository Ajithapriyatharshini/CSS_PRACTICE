class s1{
    public static void main(String [] args){
        int n = 6;

        int  fact = factorial(6);

        if(isPrime(fact)) System.out.println("is Prime");
        else {
            System.out.println("is not prime");
        }
    }

    public static int factorial(int n ){
        int fact =1;
        for(int i=n;i>=1;i--){
            fact *=i;
        }

        return fact;
    }

    public static boolean isPrime(int n){

        for(int i =2 ;i*i<n;i++){
            if(n%i ==0) return false;
        }

        return true;
    }
}