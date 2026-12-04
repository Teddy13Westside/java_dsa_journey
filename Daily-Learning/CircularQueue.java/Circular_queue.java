public class Circular_queue 
{
    //Circular Queue using Array
    //keep one array location empty to handle edge case
    //front points to the empty location before the 1st element
    //rear points to last inserted element
    //Empty : front == rear
    //Full : (rear + 1) % size 
    //as 1 location is always emtpy array of size N will only store N - 1 elements


    int size;
    int front;
    int rear;
    int queue[];

    //Constructor
    //creates a circular queue
    //initially front = rear = 0
    //queue is empty now
    Circular_queue(int size)
    {
        this.size = size;
        front = 0;
        rear = 0;
        queue = new int[size];
    }

    //isFull
    public boolean isFull()
    {
        return (rear + 1) % size == front;
    }

    //isEmpty
    public boolean isEmpty()
    {
        return front == rear;
    }

    //enqueue
    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is Full");
            return;
        }

        rear = (rear + 1) % size;
        queue[rear] = value;
        System.out.println(value + " inserted");
    }

    //dequeue
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        front = (front + 1) % size;
        return queue[front];
    }

    public int peekFront()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        int element = queue[(front + 1) % size];
        return element;
    }

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println("Front");
        int i = (front + 1) % size;
        do
        {
            System.out.println(queue[i] + " ");

            i = (i + 1) % size;
        }
        while(i != (rear + 1) % size);
        
    }
}
