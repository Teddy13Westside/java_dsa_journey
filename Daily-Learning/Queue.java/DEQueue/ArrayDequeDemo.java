package DEQueue;
import java.util.ArrayDeque;
import java.util.Queue;


public class ArrayDequeDemo 
{
    static void demoArrayDequeue()
    {
        ArrayDeque<Integer> mydata = new ArrayDeque<>();
        //Queue<Integer> myQueue = new ArrayDeque<>();

        //stack
        mydata.push(1);
        mydata.push(3);
        System.out.println(mydata);
        System.out.println(mydata.pop());

        //queue
        mydata.offer(2);
        mydata.offer(4);
        System.out.println(mydata);
        System.out.println(mydata.poll());

        //Deque
        mydata.addFirst(1);
        mydata.addFirst(2);
        System.out.println(mydata);
        System.out.println(mydata.removeFirst());
        mydata.addLast(3);
        mydata.addLast(4);
        System.out.println(mydata);
        System.out.println(mydata.removeLast());
    }
    public static void main(String[] args) 
    {
        demoArrayDequeue();
    }
}
