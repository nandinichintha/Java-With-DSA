class StudentData{
    
    String name;
    int id;
    float salaray;
    String email;
    String role;
    static String company="google";

    public StudentData(String name,int id,float salaray,String email,String role){
        this.name=name;
        this.id=id;
        this.salaray=salaray;
        this.email=email;
        this.role=role;
    }
        public void displayDetails();{
        System.out.println("Name is: "+this.name);
        System.out.println("Id is: "+this.id);
        System.out.println("Salaray is: "+this.salaray);
        System.out.println("Email is: "+this.email);
        System.out.println("Role is: "+this.role);
        System.out.println("Company is: "+StudentData.company);
    }
}
public class Student{
        public static void main(String args[])
        {
            StudentData s1 = new StudentData("Nandini",123,50000f,"nandu@gmail.com","manager");
            s1.displayDetails();
        }
    }