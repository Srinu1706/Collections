package Comparator;

import java.util.ArrayList;
import java.util.List;

class student{
    int Id;
    String Name;
    int Marks;

    public student(int id, String name, int marks) {
        Id = id;
        Name = name;
        Marks = marks;
    }

    @Override
    public String toString() {
        return "student{" +
                "Id=" + Id +
                ", Name='" + Name + '\'' +
                ", Marks=" + Marks +
                '}';
    }
}
public class Level_2_2 {
    public static void main(String[] args) {
        List<student> l = new ArrayList<>();
        l.add(new student(1, "Alice", 35));
        l.add(new student(2, "Bob", 75));
        l.add(new student(3, "Smith", 80));
        l.add(new student(4, "John", 35));
//        l.sort((m1,m2)->(m2.Marks- m1.Marks));
//        System.out.println("Sort By Highest Marks");
//        for (student students:l){
//            System.out.println(students);
//        }
        l.sort((m1, m2) -> {
            if (m2.Marks != m1.Marks) {
                return m2.Marks - m1.Marks;
            } else {
                return m1.Name.compareTo(m2.Name);
            }
        });
        for (student students : l) {
            System.out.println(students);

        }
    }}
