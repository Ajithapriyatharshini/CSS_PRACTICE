class swap{
    public static void main(String[]args){
        String a="hello";
        char[]c=a.toCharArray();
         int i=0;
         int j=a.length()-1;
         System.out.println(a);
         

         while(i<j){
            char temp = c[i];
            c[i] = c[j];
            c[j] =temp;
            i++;
            j--;
         }

         System.out.println(c);



    }
}