import java.util.Scanner;
class CheckPos
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

       int x=sc.nextInt();
       int y=sc.nextInt();

       if(x>0  && y<0)
       {
        System.out.println("Q3");
       }
    }
}