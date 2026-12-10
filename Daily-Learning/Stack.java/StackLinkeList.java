public class StackLinkeList 
{
    Node top;

    StackLinkeList()
    {
        top = null;
    }

    //push
    public void push(int value)
    {
        Node newNode = new Node(value);

        newNode.next = top;
        top = newNode;

        System.out.println(value + " pushed");
    }

    //pop
    public int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }

        int value = top.data;
        top = top.next;

        return value;
    }

    //peek  --  top element
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        return top.data;
    } 

    //peek  --  at position     --  position starts from 1
    public int peekAtPosition(int position)
    {
        if(position <= 0 )
        {
            System.out.println("Invalid Psoition");
            return -1;
        }

        Node currNode = top;
        int count = 1;

        while(currNode != null && count < position)
        {
            currNode = currNode.next;
            count++;
        }

        if(currNode == null)
        {
            System.out.println("Position doesn't exist");
            return -1;
        }

        return currNode.data;
    }

    //isEmpty
    public  boolean isEmpty()
    {
        return top == null;
    }

    //display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return ;
        }

        System.out.println("Top");
        Node temp = top;

        while(temp != null)
        {
            System.out.println("| "+temp.data+" |");
            System.out.println("---");

            temp = temp.next;
        }
    }
}
