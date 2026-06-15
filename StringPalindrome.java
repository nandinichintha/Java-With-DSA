import java.util.*;
class StringPalindrome
{
    public static void main(String args[])
    {
        String s= "bits";
        int len=s.length();
        String rev="";
        for(int i=len-1;i>=0;i--){
            rev=rev+s.charAt(i);
        }
        if(rev.equals(s)){
        System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
}