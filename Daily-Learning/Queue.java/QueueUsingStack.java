import java.util.ArrayDeque;
//import java.util.Stack;

public class QueueUsingStack 
{
    ArrayDeque<Integer> insertStack = new ArrayDeque<>();
    ArrayDeque<Integer> deleteStack = new ArrayDeque<>();
   
    public void enqueue(Integer data)
    {
        insertStack.push(10);
    }

    public Integer dequeue()
    {
        if(insertStack.isEmpty() && deleteStack.isEmpty())
            return -1;

        if(!deleteStack.isEmpty())
            return deleteStack.pop();

        while(!insertStack.isEmpty())
        {
            deleteStack.push(insertStack.pop());
        }
        return deleteStack.pop();
    }
    public static void main(String[] args) 
    {
        
    }
}
