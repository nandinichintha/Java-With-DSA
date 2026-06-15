abstract class Bank
{
    //abstract method
    abstract public void loan(float perc);
     //non abstract method
     public static void netBanking()
    {
        System.out.println("Yes net banking service available");
    }
}
class HDFC extends Bank
{
    public void loan(float perc)
     {
        System.out.println("HDFC gives loan"+perc+"ROI");
    }
}
class SBI extends Bank
{
    public void loan(float perc)
    {
        System.out.println("SBI gives loan"+perc+"ROI");
    }
}

class MyMainClass
{
    public static void main(String args[])
    {
        HDFC hobj=new HDFC();
        hobj.loan(6.9f);
        SBI sobj=new SBI();
        sobj.loan(13.4f);
        sobj.netBanking();
    }
}