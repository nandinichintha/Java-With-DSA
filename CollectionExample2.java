import java.util.*;
class CollectionExample2
{
    public static void main(String args[])
    {
        Stack<String>stack=new Stack<String>();
        stack.push("apple");
        stack.push("mango");
        stack.push("orange");
        stack.push("kiwi");
        
        stack.pop();
        System.out.println(stack.size());
    }
}