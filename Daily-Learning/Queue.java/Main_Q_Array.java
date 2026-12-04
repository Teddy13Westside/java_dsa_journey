public class Main_Q_Array 
{
    public static void main(String[] args) 
    {
        queueArray queue = new queueArray(5);

        queue.display();
        System.out.println("Is Full: " + queue.isFull());

        queue.enqueue(10);
        //queue.display();

        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.display();
        System.out.println("Is Empty: " + queue.isEmpty());

        System.out.println("First Element: " + queue.first());
        System.out.println("Last Element: " + queue.last());

        System.out.println("Deleted: " + queue.dequeue());
        System.out.println("Is Full: " + queue.isFull());

        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        System.out.println("Deleted: " + queue.dequeue());

        System.out.println("Is Empty: " + queue.isEmpty());
        queue.display();

        

    }
}
