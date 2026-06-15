import java.util.*;
class MandiWala
{
    public static void main(String args[])
    {
        HashMap<String,Integer> menu = new HashMap<String,Integer>();
        menu.put("briyani",450);
        menu.put("starters",500);
        menu.put("butter chicken",399);
        menu.put("juicy mandi",400);
        int total=0;
        Scanner sc=new Scanner(System.in);
        String choice = "yes";
        while(!choice.equals("no")){
        System.out.print("Enter item: ");
        String item = sc.next();
        if(menu.containsKey(item)){
        total += menu.get(item);
        System.out.println("Added. Current total = " + total);
        } else {
        System.out.println("Item not found");
        }
        System.out.print("Add more? yes/no: ");
        choice = sc.next();
        }
        System.out.println("Final total = " + total);
     }
}
