
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Employees{
    private int id;
    private String name;
    private int salary;


    public Employees(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee [" +
                "id = " + id +
                ", name = '" + name + '\'' +
                ", salary = " + salary +
                ']';
    }
}

public class Task7 {
    public static void main(String[] args) {
        List<Employees> listOfEmployees=new ArrayList<>();

        Comparator<Employees> compareByName=new Comparator<Employees>() {
            @Override
            public int compare(Employees e1, Employees e2) {
                int comparing=e1.getName().compareToIgnoreCase(e2.getName());
                return comparing;
            }
        };

        Comparator<Employees> compareBySalary=new Comparator<Employees>() {
            @Override
            public int compare(Employees e1, Employees e2) {
                if(e1.getSalary()>e2.getSalary())
                    return 1;
                else
                    return -1;
            }
        };

        Employees emp1 = new Employees(101, "Alice Smith", 65000);
        Employees emp2 = new Employees(102, "Bob Jones", 72000);
        Employees emp3 = new Employees(103, "Charlie Brown", 58000);
        Employees emp4 = new Employees(104, "Diana Prince", 95000);
        Employees emp5 = new Employees(105, "Evan Wright", 61000);
        Employees emp6 = new Employees(106, "Fiona Gallagher", 83000);

        listOfEmployees.add(emp3);
        listOfEmployees.add(emp5);
        listOfEmployees.add(emp4);
        listOfEmployees.add(emp1);
        listOfEmployees.add(emp6);
        listOfEmployees.add(emp2);

        System.out.println("before sorting: ");
        for(Employees employee:listOfEmployees){
            System.out.println(employee);
        }

        Collections.sort(listOfEmployees,compareByName);

        System.out.println("after sorting by name: ");
        for(Employees employee:listOfEmployees){
            System.out.println(employee);
        }


        Collections.sort(listOfEmployees,compareBySalary);

        System.out.println("after sorting by salary: ");
        for(Employees employee:listOfEmployees){
            System.out.println(employee);
        }

    }
}
