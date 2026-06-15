import java.util.*;
class SumofDigit{
    public static void main(String args[])
    {
        int[] arr={54,93,12,65};
        int total = 0;
        for(int num : arr){
            while (num > 0){
                total +=num%10;
                num /=10;
            }
        }
        System.out.println(total);
    }
}