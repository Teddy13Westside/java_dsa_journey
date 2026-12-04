public class queueArray 
{
    int size;
    int front;
    int rear;
    int queue[];

    queueArray(int size)
    {
        this.size = size;

        queue = new int[size];

        front = -1;
        rear = -1;
    }

    //Enqueue
    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is Full");
            return;
        }

        rear++;
        queue[rear] = value;
        System.out.println(value + " inserted");
    }

    //Dequeue
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        front++;
        return queue[front];
    }

    //isEmpty
    public boolean isEmpty()
    {
        return front == rear;
    }

    //isFull
    public boolean isFull()
    {
        return rear == size - 1;
    }

    //1st element
    public int first()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return queue[front + 1];
    }

    //last element
    public int last()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return queue[rear];
    }

    
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return ;
        }

        System.out.println("Front");
        for(int i=front+1; i<=rear; i++)
        {
            System.out.println(queue[i]);
            System.out.println("------");
        }
        System.out.println("Rear");
    }
}
