import java.util.*;
class OnlineShopping
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String newItem=sc.nextLine();
        List<String>products=new ArrayList<String>();
        products.add("mobile");
        products.add("laptop");
        products.add("Ac");
        products.add("microwave");
        products.get(2)
        boolean undi=false;
        for(String ele:products){
            if(ele.equals(newItem)){
                undi=true;
                break;
            }
        }
        if(undi==true){
            System.out.println("Already exists");
        }
        else
    }
}