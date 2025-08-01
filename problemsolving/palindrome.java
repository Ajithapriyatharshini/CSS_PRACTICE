class palindrome{
    public static void main(String[]args){
        String a="hello";
        String rev="";
        for(int i=a.length()-1; i>=0;i--){
            rev+=a.charAt(i);
        }
        System.out.println(rev);
        if(rev==a){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }

        if(isPalindrome(a)){
            System.out.println("Is Palindrome");
        }
        else{
            System.out.println("Is not a palindrome");
        }

    }

    public static boolean isPalindrome(String s){
        int l=0, r = s.length()-1;
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }

        return true;

    }
}