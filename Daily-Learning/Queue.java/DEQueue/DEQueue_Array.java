package DEQueue;

public class DEQueue_Array 
{
    //create dequeue, set variables
    int front;
    int rear;
    int size;
    int dequeue[];

    DEQueue_Array(int size)
    {
        this.size = size;
        dequeue = new int[size];

        front = -1;
        rear = -1;
    }

    //insert from front
    public void insertFront(int value)
    {
        //check overflow
        if((front == 0 && rear == size - 1) || front == rear + 1)
        {
            System.out.println("DEQueue Overflow");
            return;
        }

        //if empty
        if(front == -1)
        {
            front = rear = 0;
        }

        //check circular movement
        else if(front == 0)
        {
            front = size - 1;
        }

        //move front
        else
        {
            front--;
        }

        //insert
        dequeue[front] = value;
        System.out.println(value + " inserted at front");
    }

    //insert from rear
    public void insertRear(int value)
    {
        if((front == 0 && rear == size - 1) || front == rear + 1)
        {
            System.out.println("DEQueue Overflow");
            return;
        }

        if(front == -1)
        {
            front = rear = 0;
        }
        else if(rear == size - 1)
        {
            rear = 0;
        }
        else
        {
            rear++;
        }

        dequeue[rear] = value;
        System.out.println(value + " inserted at rear");

    }

    //delete from rear
    public int deleteRear()
    {
        //check underflow
        if(rear == -1)
        {
            System.out.println("DEQueue Underflow");
            return -1;
        }

        int value = dequeue[rear];

        //single element
        if(front == rear)
        {
            front = rear = -1;
        }

        else if(rear == 0)
        {
            rear = size - 1;
        }

        else
        {
            rear--;
        }

        return value;
    }

    //delete from front
    public int deleteFront()
    {
        if(front == -1)
        {
            System.out.println("DEQueue Underflow");
            return -1;
        }

        int value = dequeue[front];

        if(front == rear)
        {
            front = rear = -1;
        }
        else if(front == size - 1)
        {
            front = 0;
        }
        else
        {
            front++;
        }

        return value;
    }


    public void display()
    {
        if(front == -1)
        {
            System.out.println("DEQueue is Empty");
            return ;
        }

        int i = front;
        while(true)
        {
            System.out.print(dequeue[i] + " ");

            if(i == rear)
            {
                break;  //to prevent infinite loop
            }

            i = (i + 1) % size;
        }
        System.out.println();
    }
}
