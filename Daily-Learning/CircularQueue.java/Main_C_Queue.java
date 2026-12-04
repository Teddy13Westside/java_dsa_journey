public class Main_C_Queue 
{
    public static void main(String[] args) 
    {
        Circular_queue queue = new Circular_queue(7);

        queue.display();
        System.out.println("Is Empty: " + queue.isEmpty());

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60);

        //queue.display();

        System.out.println("Is Full: " + queue.isFull());

        System.out.println("Front Element: " + queue.peekFront());

        queue.enqueue(70);

        System.out.println("Delete: " + queue.dequeue());
        System.out.println("Delete: " + queue.dequeue());
        queue.display();

        queue.enqueue(70);
        queue.enqueue(80);
        queue.display();
        System.out.println("Is Full: " + queue.isFull());
        System.out.println("Front Element: " + queue.peekFront());

    }
}
