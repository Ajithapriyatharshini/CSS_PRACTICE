public class foo
{
    public static void main(String[]args){
        String s = "abcdefg";
        int k= 3;
        System.out.println(s);
        char[] ch = s.toCharArray();

        reverse(ch, 0, k);
        System.out.println(ch);
    }

    public static void reverse(char[] ch, int l, int r){

        while(l<r){
            char temp = ch[l];
            ch[l] = ch[r];
            ch[r] = temp;
            l++;
            r--;
        }
    }
}