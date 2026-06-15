class Student{
    
    String name;
    int id;
    float salaray;
    String email;
    String role;
    static String company="google";

    public Student(String name,int id,float salaray,String email,String role){
        this.name=name;
        this.id=id;
        this.salaray=salaray;
        this.email=email;
        this.role=role;
    }
        public void displayDetails(){
        System.out.println("Name is: "+this.name);
        System.out.println("Id is: "+this.id);
        System.out.println("Salaray is: "+this.salaray);
        System.out.println("Email is: "+this.email);
        System.out.println("Role is: "+this.role);
        System.out.println("Company is: "+Student.company);
    }
}
public class StudentData{
        public static void main(String args[])
        {
            Student s1 = new Student("Nandini",20,50000f,"nandu@gmail.com","manager");
            Student s2 = new Student("Karthik",31,10000f,"karthik@gmail.com","HR");
            s1.displayDetails();
            s2.displayDetails();
        }
    }