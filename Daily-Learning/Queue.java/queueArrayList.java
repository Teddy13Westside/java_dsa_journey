import java.util.ArrayList;

public class queueArrayList 
{
    int size = 0;
    ArrayList<Integer> values;

    queueArrayList(int size)
    {
        this.size = size;
        values = new ArrayList<>();
    }

    boolean isEmpty()
    {
        return (this.values.size() == 0);
    }

    boolean isFull()
    {
        return (this.values.size() == this.size);
    }
    public void enqueue(Integer data)
    {
        if(isFull())
        {
            System.out.println("Queue is Full");
            return;
        }

        this.values.addLast(data);
    }

    public Integer dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return this.values.removeFirst();
    }

    public Integer first()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return this.values.getFirst();
    }

    public Integer last()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return this.values.getLast();
    }

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return ;
        }

        System.out.println(values);
    }
}
