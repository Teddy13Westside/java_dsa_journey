public class Main_Q_LL 
{
    public static void main(String[] args) 
    {
        queueLL queue = new queueLL();

        queue.display();
        System.out.println("Is Empty? " + queue.isEmpty());

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.display();

        System.out.println("Front element: " + queue.peek());

        System.out.println("Deleted: " + queue.dequeue());
        queue.display();

        System.out.println("Front element: " + queue.peek());
        System.out.println("Deleted: " + queue.dequeue());
        System.out.println("Deleted: " + queue.dequeue());
        System.out.println("Deleted: " + queue.dequeue());
        System.out.println("Deleted: " + queue.dequeue());


        queue.display();
        System.out.println("Is Empty? " + queue.isEmpty());
        System.out.println("Front element: " + queue.peek());
        System.out.println("Deleted: " + queue.dequeue());

    }
}
