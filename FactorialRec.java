class FactorialRec
{
    public static int fact(int n)
    {
        //base case
        if(n==1)
        {
            return 1;
        }
        //recursive call
        else{
            return n*fact(n-1);
        }
    }
    public static void main(String args[])
    {
        System.out.println(fact(5));
    }
}