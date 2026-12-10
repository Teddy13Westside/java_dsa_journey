public class Main_AL_Stack 
{
    public static void main(String[] args) 
    {
        StackArrayLists stack = new StackArrayLists(5);

        stack.display();
        System.out.println("Is Empty? " + stack.isEmpty());

        stack.push(2);
        stack.push(4);
        stack.push(6);
        stack.push(8);
        stack.push(0);

        stack.display();

        System.out.println(stack.peek());

        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());

        System.out.println(stack.peek());

        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());

        stack.display();
    }
}
