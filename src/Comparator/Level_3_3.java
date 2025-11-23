package Comparator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Student{
    String name;
    String course;
    int marks;

    public Student(String name, String course, int marks) {
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", course='" + course + '\'' +
                ", marks=" + marks +
                '}';
    }
}

//You are given a list of Student objects.
//Each student has:
//name course marks
//course (like "Java", "Python", "DevOps")
//Group students by their course
//Inside each course group, sort students by marks descending
//Print output course-wise
public class Level_3_3 {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Srinivas","java",25));
        list.add(new Student("Sharan","Python",90));
        list.add(new Student("Ravi","java",70));
        list.add(new Student("Pawan sai","devops",95));
        list.add(new Student("Mahesh","Python",60));
        list.add(new Student("satish","Mern",80));
        Map<String,List<Student>> map= new HashMap<>();
        for(Student s:list){
        map.computeIfAbsent(s.course,c->new ArrayList<>()).add(s);
        }

        for (List<Student> students:map.values()){
        students.sort((s1,s2)->(s2.marks-s1.marks));
        }

      for (Map.Entry<String,List<Student>> entry:map.entrySet()){
          System.out.println("course - "+entry.getKey());
          for (Student s:entry.getValue()){
              System.out.println(s.name+" "+s.marks);
          }
          System.out.println();
         }
        }

    }


