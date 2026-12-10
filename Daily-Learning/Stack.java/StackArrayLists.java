import java.util.ArrayList;

public class StackArrayLists 
{
    int size = 0;
    //int top;
    ArrayList<Integer> values;

    StackArrayLists(int size)
    {
        this.size = size;
        //top = -1;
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

    public void push(Integer data)
    {
        if(isFull())
        {
            System.out.println("Stack is Full");
            return ;
        }

        this.values.addLast(data);
    }

    public Integer pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        return this.values.removeLast();
    }

    public Integer peek()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        return this.values.getLast();
    }

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return ;
        }
        
        System.out.println(values);
    }
}
