 class pr{
    public static void main (String [] args){
        int n=2345;
        int lastdigit=0;
        while(n>0){
            lastdigit=n%10;
            n=n/10;
        }
        System.out.println(lastdigit);
    }
}