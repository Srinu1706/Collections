package Comparator;

import java.util.ArrayList;
import java.util.List;

class Employee {
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}

public class Level_2 {
    public static void main(String[] args) {
        List<Employee> l= new ArrayList<>();

        l.add(new Employee(2,"Mangalam Srinu",40000));
        l.add(new Employee(3,"Jali Reddy",25000));
        l.add(new Employee(4,"Shikawath",5000));
        l.add(new Employee(1,"Pushpa",50000));
        l.sort((i1,i2)->Double.compare(i2.salary ,i1.salary));
        for ( Employee employee:l){
            System.out.println(employee);
        }
    }

}
