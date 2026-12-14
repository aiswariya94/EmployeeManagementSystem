
import java.util.ArrayList;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
class Employee{
    private int id;
    private String name;
    private String role;
    private double salary;
    public Employee(int id,String name,String role,double salary) {
        this.id=id;
        this.name=name;
        this.role=role;
        this.salary=salary;
    }
    public int getId() {
        return id;
    } 
    public String getName() {
        return name;
    }
    public String getRole() {
        return role;
    }  
    public double getSalary() {
        return  salary;
    } 
    public void setName(String name) {
        this.name=name;
    }
    public void setRole(String role) {
        this.role=role;
    }
    public void setSalary(double salary) {
        this.salary=salary;
    }
    @Override 
    public String toString() {
        return id+ " " + name + " " + role + " " + salary;
    }
    }
class EmployeeService {
   private Map<Integer,Employee> employees=new LinkedHashMap<>();
    public void addEmployee(Employee e) {
        if(!(employees.containsKey(e.getId()))) {
            employees.put(e.getId(), e);
            System.out.println("Added Successfully ");
        }
        else {
            System.out.println("Employee ID already exists ");
        }
       
       
    }
    public void viewEmployees() {
        if(employees.isEmpty()) {
            System.out.println("No employees yet");
        }
        else {
            for(Employee emp: employees.values()) {
                System.out.println(emp);
            }
        }
}
    public void deleteEmployee(int id) {
        if(!(employees.containsKey(id))) { 
            System.out.println("Employee not Found ");
        }
        else {
            employees.remove(id);
            System.out.println("Employee Deleted ");
        }
    }
    public void updateEmployee(int id,String name,String role,double salary) {
        if(!(employees.containsKey(id))) { 
            System.out.println("Employee Not Found ");
        }
        else {
           Employee emp=employees.get(id);
           emp.setName(name);
           emp.setRole(role);
           emp.setSalary(salary);
           System.out.println(" Employee Updated " );
        }

    }
    public void viewSortedBySalary() {
         if(employees.isEmpty()) {
            System.out.println("No Employees Yet ");
            return;
        }
        Comparator<Employee> bySalary=(a,b)->Double.compare(a.getSalary(),b.getSalary());
        ArrayList<Employee> copy=new  ArrayList<>(employees.values());
        copy.sort(bySalary);
        for(Employee emp:copy) {
            System.out.println(emp);
        }
    }
    public void viewSortedByName() {
        if(employees.isEmpty()) {
            System.out.println("No Employees Yet ");
            return;
        }
        Comparator<Employee> byName=(a,b)->a.getName().compareTo(b.getName());
        ArrayList<Employee> copy=new ArrayList<>(employees.values());
        copy.sort(byName);
        for(Employee emp:copy) {
            System.out.println(emp);
        }
        }
    public void viewAboveSalary(double min) {
         if(employees.isEmpty()) {
            System.out.println("No Employees Yet ");
            return;
        }
        ArrayList<Employee> copy=new ArrayList<>(employees.values());
        copy.removeIf(e->e.getSalary()<min);
        for(Employee emp:copy) {
            System.out.println(emp);
        }
    }    
    }

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        EmployeeService service=new EmployeeService();
        
    
        while(true) {
            System.out.println("1.Add");
            System.out.println("2.View");
            System.out.println("3.Update");
            System.out.println("4.Delete");
            System.out.println("5.View sorted by salary");
            System.out.println("6.View sorted by name");
             System.out.println("7.View above salary ");
            System.out.println("8.Exit");
           
         try{
            System.out.println("Enter Your choice");
            int n=sc.nextInt();
            switch(n) {
                
             case 1:
             {

                System.out.println("Enter Id ");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Your Name");
                String name=sc.nextLine();
                System.out.println("Enter Role ");
                String role=sc.nextLine();
                System.out.println("Enter Salary");
                double salary=sc.nextDouble();
                Employee emp=new Employee(id,name,role,salary);
                service.addEmployee(emp);
                break;
                }
              
             case 2: 
             {
                service.viewEmployees();
                break;
            }
            
            case 3:
             {

                System.out.println("Enter ID: ");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Your Name");
                String name=sc.nextLine();
                System.out.println("Enter Role ");
                String role=sc.nextLine();
                System.out.println("Enter Salary");
                double salary=sc.nextDouble();
                service.updateEmployee(id, name, role, salary);
                break; 
            }
            
            case 4: 
             {
                System.out.println("Enter ID: ");
                int id=sc.nextInt();
                service.deleteEmployee(id);
                break;          
            }
            case 5: 
            {
                service.viewSortedBySalary();
                break;
               
            }
            case 6: 
            {
                service.viewSortedByName();
                break;
            }
            case 7:
            {
                System.out.println("Enter Minimum Salary ");
                double min=sc.nextDouble();
                service.viewAboveSalary(min);
                break;
            }
            case 8: 
            {
                System.out.println("GoodBye");
                return; 

            }

                
            }


        }
    
    catch(InputMismatchException e) {
        System.out.println("Enter a Number ");
        sc.nextLine();
        

    }
    }
    }
    
}
