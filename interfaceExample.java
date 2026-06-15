interface Animal
{
    int legs=4;
    public void eat();
    public void sound();
}

class Cat implements Animal{
    public void eat()
    {
        System.out.println("Cat eats fish...");
    }
    public void sound(){
        System.out.println("Meoow");
    }
}
class Lion implements Animal{
    public void eat()
    {
        System.out.println("Lion eats flesh");
    }
    public void sound(){
        System.out.println("Roar");
    }
    public void hasLegs()
    class InterfaceExample
    {
        public static void main(String args[])
        {
            Lion lobj=new Lion();
            lobj.eat();
            lobj.sound();
        }
    }
}