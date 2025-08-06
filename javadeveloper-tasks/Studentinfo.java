import java.util.*;
class Studentt {
    public int id;
    public String name;
    public double marks;

    public Studentt(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public void display() {
        System.out.println("ID:" +id + ", Name:" + name + ", Marks:" + marks);
    }
}

class Studentinfo
{
   private static ArrayList <Studentt> studentlistt = new ArrayList<>();
   private  static Scanner sc = new Scanner(System.in);

    public static void main(String args[])
    {
        int choice=0;
        while(choice!=5)
        {
            System.out.println("\n--- Student Record Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1 -> addStudentt();
                case 2 -> viewStudentt();
                case 3 -> updateStudentt();
                case 4 -> deleteStudentt();
                case 5 -> System.out.println("Exiting...!");
                default -> System.out.println("Enter valid choice");

            }
        }
    }
     private static void addStudentt()
     {
         System.out.print("Enter Id:");
         int id= sc.nextInt();
         sc.nextLine();
         System.out.print("Enter name:");
         String name =sc.nextLine();
         System.out.print("Enter marks:");
         double marks = sc.nextDouble();

         studentlistt.add(new Studentt(id,name,marks));
         System.out.println("Student Added..!");
     }

     private static void viewStudentt()
     {
        if(studentlistt.isEmpty()){
            System.out.println("No records found");
        }
        else {
            for (Studentt s : studentlistt){
                s.display();
            }
        }
     }

    private static void updateStudentt() {
        System.out.print("Enter id: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Studentt s : studentlistt) {
            if (s.id == id) {
                System.out.print("Enter name: ");
                s.name = sc.nextLine();

                System.out.print("Enter marks: ");
                s.marks = sc.nextDouble();

                System.out.println("Student Updated..!");
                return;
            }
        }
        System.out.println("Student not found");
    }


    private static void deleteStudentt()
     {
         System.out.println("Enter id to delete:");
         int id = sc.nextInt();
         for (int i=0;i<studentlistt.size();i++)
         {
             if(studentlistt.get(i).id == id){
                 studentlistt.remove(i);
                 System.out.println("Student deleted");
                 return;
             }
         }
         System.out.println("Student not found.");
     }



}