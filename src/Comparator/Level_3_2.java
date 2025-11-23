package Comparator;
//8️⃣ Group and sort employees by department, then by salary Given list of Employees:
// Group them department-wise, then sort each
//        group by salary descending.
//        Example Output:
//        Department: HR Ravi - 60000 Kiran - 45000 Department:
//        IT Srinivas - 90000 Anil - 85000

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


class employee {
    String name;
    String department;
    double salary;

    public employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " - " + salary;
    }
}public class Level_3_2 {
    public static void main(String[] args) {
        List<employee> list = new ArrayList<>();
        list.add(new employee("Srinivas", "IT", 90000));
        list.add(new employee("Anil", "IT", 85000));
        list.add(new employee("Ravi", "HR", 60000));
        list.add(new employee("Kiran", "HR", 45000));
        list.add(new employee("Mahesh", "Finance", 70000));
        list.add(new employee("Arjun", "Finance", 55000));

        Map<String,List<employee>> map= new HashMap<>();
        for (employee e:list){
            map.computeIfAbsent(e.department,k-> new ArrayList<>()).add(e);
        }
        for (List<employee> employees:map.values()){
            employees.sort((e1,e2)->Double.compare(e2.salary,e1.salary));
        }
        for (Map.Entry<String, List<employee>> entry : map.entrySet()) {
            System.out.println("Department: " + entry.getKey());

            for (employee emp : entry.getValue()) {
                System.out.println(emp.name + " - " + emp.salary);
            }
            System.out.println();
        }


    }
}
