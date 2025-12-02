package set;

import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class Navv_set {
    public static void main(String[] args) {
        NavigableSet<Integer>s= new TreeSet<>();
//        s.add(2);
        s.add(10);
        s.add(9);
        s.add(1);
        s.add(51);
        s.add(30);
        s.add(20);
        s.add(40);
        s.add(70);
        s.add(60);
//        System.out.println(s.lower(10)); // return a elememt less than e
//        System.out.println(s.higher(10)); // return a elmemt greater than e
//        System.out.println(s.floor(56)); // Returns the greatest element in this set less than or equal to the given element, or null if there is no such element
//        System.out.println(s.floor(51));
//        System.out.println(s.floor(5));
//        System.out.println(s.ceiling(2));
//        System.out.println(s.ceiling(21));
        System.out.println(s.descendingSet());
//        System.out.println(s.as);
    }
}
