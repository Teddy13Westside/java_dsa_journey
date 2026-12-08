public class queueLL 
{
    Node front;
    Node rear;

    queueLL()
    {
        front = null;
        rear = null;
    }

    public void enqueue(int value)
    {
        /* 
        if(isFull())
        {
            System.out.println("Queue is Full");
            return ;
        }

        Node newNode = new Node(value);
        rear.next = newNode;
        rear = newNode;

        System.out.println(newNode + " inserted");
        */


        Node newNode = new Node(value);

        //check isEmpty
        if(isEmpty())
        {
            front = newNode;
            rear = newNode;
        }
        //queue has more than 1 node
        else
        {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println(value + " inserted");
    }

    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        int value = front.data;
        front = front.next;

        //if queue becomes empty after deletion rear also should point to null
        if(front == null)
        {
            rear = null; //to establish garbage collection
        }

        return value;
    }

    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return front.data;
    }

    public boolean isEmpty()
    {
        return front == null;   //front == null
    }

    public boolean isFull()
    {
        return front.next == null;
    }

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return ;
        }
        
        Node walker = front;
        System.out.print("Front -> ");
        while(walker != null)
        {
            System.out.print(walker.data);
            if(walker.next != null)
            {
                System.out.print(" -> ");
            }
            walker = walker.next;
        }
        System.out.print(" <- Rear\n");
    }
}
