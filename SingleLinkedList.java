class Node
{
    int data;
    Node next;
    public Node(int data){
        this.data=data;
        this.next=null;
    }
}
class SingleLinkedList
{
    Node head=null;
    public void insertAtbegin(int newdata){
        //create newNode
        Node newNode=new Node(newdata);
        if(head==null)
        {
            head=newNode;
        }
        else{
            newNode.next=head;
            head=newNode;
        }
    }
    public void display(){
        if(head==null)
        System.out.println("Empty LL");
        else{
            Node temp=head;
            while(temp!=null){
                System.out.println(temp.data);
                temp=temp.next;
            }
        }
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter n:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            System.out.println("enter data");
            int newdata=sc.nextInt();
            sll.insertAtbegin(newdata);
        }
        sll.display();
    }
}