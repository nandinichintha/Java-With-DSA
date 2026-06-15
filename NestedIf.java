import java.util.Scanner;
class NestedIf
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        float cgps=sc.nextFloat();
        if(cgpa>=7.5f)
        {
            int back=sc.nextInt();
            if(back<=2)
            {
                int coding=sc.nextInt();
                if(coding>=2)
                {
                    int comm=sc.nextInt();
                    if(comm>=60)
                    {
                        System.out.println(x: "Eligible for placements");
                    }
                    else{
                        System.out.println("Improve your comm skills");
                    }
                }
                else{
                    System.out.println(x: "sorry, you need to clear")
                }
            }
        }
    }
}