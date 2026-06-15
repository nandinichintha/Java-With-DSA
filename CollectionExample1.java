import java.util.*;
class CollectionExample1
{
    public static void main(String args[])
    {
        LinkedList<Integer>list=new LinkedList<Integer>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(2,8);
        for(int i=list.size()-1;i>=0;i--){
        System.out.println(list.get(i));
        }
    }
}