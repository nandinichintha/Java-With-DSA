class ATMDetails
{
    String card_type="debit";
    private static int pin=9701;
    int Card_no=48927929;
    int amount=10000;
    public void setPin(int newpin)
    {
        this.pin=newpin;
    System.out.println("Pin changed successfull");
    }
    public int getPin(){
        return this.pin;
    }
}
class ATM{
    public static void main(String args[])
    {
        ATMDetails SBI=new ATMDetails();
        System.out.println(SBI.getPin());
        SBI.setPin(1010);
        System.out.println(SBI.getPin());
    }
}