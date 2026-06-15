import java.util.*;
class FibonacciSeries
{
    public static int fib(int n)
    {
        //base case
        if(n==0 || n==1){
            return n;
        }
        //recurisve call
        else{
            return fib(n-2) + fib(n-1);
        }
    }
    public static void main(String args[])
    {
        System.out.println(fib(6));
    }
}