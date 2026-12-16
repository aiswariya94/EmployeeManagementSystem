
import java.util.ArrayList;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;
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
    public void printNamesAbove(double min) {
        if(employees.isEmpty()) {
            System.out.println("No Employees Yet ");
            return;
        }
        employees.values().stream().filter(e->e.getSalary()>min).map(e->e.getName()).forEach(name->System.out.println(name));
    }
    public void printTotalSalary() {
        if(employees.isEmpty()) {
            System.out.println("No Employees Yet ");
            return;
        }
        double total=employees.values().stream().mapToDouble(e->e.getSalary()).sum();
        System.out.println(total);

    }
    public void printAverageSalary() {
        if(employees.isEmpty()) {
            System.out.println("No Employees Yet ");
            return;
        }
        double average=employees.values().stream().mapToDouble(e->e.getSalary()).average().orElse(0);
        System.out.println(average);
    }
    public void highestPaidEmployee() {
        if(employees.isEmpty()) {
            System.out.println("No Employees Yet ");
            return;
        }
        Employee highestSalary=employees.values().stream().max(Comparator.comparing(Employee::getSalary)).orElse(null);
        System.out.println(highestSalary);

    }
    public void printCountPerRole() {
        if(employees.isEmpty()) {
            System.out.println("No Employees Yet ");
            return;
        }
        Map<String,Long> counts=employees.values().stream().collect(Collectors.groupingBy(Employee::getRole,Collectors.counting()));
        for(Map.Entry<String,Long> countRoles: counts.entrySet()) {
            System.out.println(countRoles.getKey() + " " + countRoles.getValue());

        }

    }
    public void searchByName(String name) {
       List<Employee> matches= employees.values().stream().filter(e->e.getName().toLowerCase().contains(name.toLowerCase())).toList();
       if(matches.isEmpty()) {
        System.out.println(" Not Found ");
        return;
       }
       for(Employee match: matches) {
        System.out.println(match);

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
            System.out.println("8.Print names above ");
            System.out.println("9.Print total salary ");
            System.out.println("10.Print average salary ");
            System.out.println("11.Highest paid employee ");
            System.out.println("12.Print count per role");
            System.out.println("13. Search by name ");
            System.out.println("14.Exit");
           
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
                System.out.println("Enter Minimum Salary ");
                double min=sc.nextDouble();
                service.printNamesAbove(min);
                break;

            }
            case 9:
            {
                service.printTotalSalary();
                break;
            }
            case 10:
            {
                service.printAverageSalary();
                break;
            }
            case 11:
            {
                service.highestPaidEmployee();
                break;

             }
             case 12:
            {
                service.printCountPerRole();
                break;
            }
            case 13:
                {
                    System.out.println("Enter Name");
                    sc.nextLine();
                    String name=sc.nextLine();
                    service.searchByName(name);
                    break;
                }
            case 14: 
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
