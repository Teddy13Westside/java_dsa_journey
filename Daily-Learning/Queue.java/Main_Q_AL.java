public class Main_Q_AL 
{
    public static void main(String[] args) 
    {
        queueArrayList queue = new queueArrayList(5);

        System.out.println("Is Empty? " + queue.isEmpty());
        queue.display();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.display();
        
        System.out.println("Is Full? " + queue.isFull());
        
        System.out.println("First Element: " + queue.first());
        System.out.println("Last Element: " + queue.last());

        queue.enqueue(60);

        System.out.println("Deleted: " + queue.dequeue());
        System.out.println("Deleted: " + queue.dequeue());

        System.out.println("First Element: " + queue.first());

        System.out.println("Deleted: " + queue.dequeue());
        System.out.println("Deleted: " + queue.dequeue());

        queue.display();


    }
}
