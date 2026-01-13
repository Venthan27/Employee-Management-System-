
import dao.EmployeeDAO;
import java.util.Scanner;
import model.Employee;


public class Main {
    public static void main(String args[]){

        EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);

        while (true) { 
            System.out.println("\n1.Add Employee");
            System.out.println("\n2.View Employee");
            System.out.println("\n3.Update Salary");
            System.out.println("\n4.Delete Employee");
            System.out.println("\n5.Exit");
            System.out.println("\nChoose Option");
            int choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.print("Emp Id:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    

                    System.out.print("Name:"); 
                    String name = sc.nextLine();
                    System.out.print("Department:"); 
                    String dept = sc.nextLine();
                    System.out.print("Salary:");double sal = sc.nextDouble();

                    dao.addEmployee(new Employee(id, name, dept, sal));
                    break;
                case 2:
                    dao.viewEmployee();
                    break;
                case 3:
                    System.out.print("Emp id:");
                    int eid = sc.nextInt();
                    System.out.print("New Salary:");
                    double esal=sc.nextDouble();
                    dao.updateSalary(eid, esal);
                    break;
                case 4:
                    System.out.println("Emp Id:");
                    int did=sc.nextInt();
                    dao.deleteEmployee(did);
                    break;
                case 5:
                    System.out.println("Thank you");
                    System.exit(0);


            }


            
        }
    }
    
    
}
