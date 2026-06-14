
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee>{
    private int id;
    private String name;
    private int salary;


    public Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee [" +
                "id = " + id +
                ", name = '" + name + '\'' +
                ", salary = " + salary +
                ']';
    }

    @Override
    public int compareTo(Employee that) {
        if(this.id> that.id)
            return 1;
        else
            return -1;
    }
}

public class Task6 {
    public static void main(String[] args) {

        List<Employee> listOfEmployees=new ArrayList<>();

        Employee emp1 = new Employee(101, "Alice Smith", 65000);
        Employee emp2 = new Employee(102, "Bob Jones", 72000);
        Employee emp3 = new Employee(103, "Charlie Brown", 58000);
        Employee emp4 = new Employee(104, "Diana Prince", 95000);
        Employee emp5 = new Employee(105, "Evan Wright", 61000);
        Employee emp6 = new Employee(106, "Fiona Gallagher", 83000);

        listOfEmployees.add(emp3);
        listOfEmployees.add(emp5);
        listOfEmployees.add(emp4);
        listOfEmployees.add(emp1);
        listOfEmployees.add(emp6);
        listOfEmployees.add(emp2);

        System.out.println("before sorting: ");
        for(Employee employee:listOfEmployees){
            System.out.println(employee);
        }

        Collections.sort(listOfEmployees);

        System.out.println();
        System.out.println("After sorting");
        for(Employee employee:listOfEmployees){
            System.out.println(employee);
        }
    }
}
