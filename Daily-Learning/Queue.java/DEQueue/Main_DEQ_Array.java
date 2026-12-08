package DEQueue;

public class Main_DEQ_Array 
{
    public static void main(String[] args) 
    {
        DEQueue_Array deq = new DEQueue_Array(5);

        deq.display();

        deq.insertRear(10);
        deq.insertRear(20);
        deq.insertRear(30);

        deq.display();

        deq.insertFront(5);
        deq.insertFront(2);

        deq.display();

        System.out.println("Deleted: " + deq.deleteFront());
        deq.display();

        System.out.println("Deleted: " + deq.deleteRear());
        deq.display();

        deq.insertFront(3);
        deq.insertRear(25);

        deq.display();
    }
}
