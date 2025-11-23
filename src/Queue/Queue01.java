package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class Queue01 {

    // its like a FIFO
    //if iam working with add() ilegelalState exception when no space is currently Avalible
    //if iam working with offer() if there is a no sapce it will not throw any error it will return a special value
    //No such Elemnt exception occures when i am trying to remove() even my queue is empty (RunTime exception)
    // poll () offers no exception even when my queue is empty it will return empty queue
    //Diff b/w Arrays and collections
    //expalin differnce blw collection vs collections vs collections frameworks
    //d/f b/w List vs Set
    //set vs map
    //Array list vs linked list,vector,CopyOnWriteArrayLis
    //Has
    public static void main(String[] args) {
        Queue<Integer> queue= new LinkedList<>();

    }
}
