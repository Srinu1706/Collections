package set;

import java.util.SortedSet;
import java.util.Spliterator;
import java.util.TreeSet;

public class Sortt_Set {
    public static void main(String[] args) {
        SortedSet<Integer> s=new TreeSet<>();
        s.add(2);
        s.add(10);
        s.add(1);
        s.add(50);
        s.add(30);
        s.add(20);
        s.add(40);
        s.add(70);
        s.add(60);
        System.out.println(s.first()) ; // returns the least element in the list
        System.out.println(s.last());   // returns the highest element in the set
        System.out.println(s.headSet(2)); // returns the less than that element here that is exclusive
        System.out.println(s.tailSet(30)); // returns the gretaer  than equal to  that element here that is inclusive
        System.out.println(s.subSet(10,60)); // returns the portion of elemnts where from is inclusive and to is exclusive



    }
}
