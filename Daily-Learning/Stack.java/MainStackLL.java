public class MainStackLL 
{
    public static void main(String[] args) 
    {
        StackLinkeList stack = new StackLinkeList();
        
        stack.display();

        System.out.println("Is Empty: " + stack.isEmpty());

        stack.push(10);
        //stack.display();

        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        stack.display();

        System.out.println("Top Element: " + stack.peek());

        System.out.println("At Position 1: " + stack.peekAtPosition(1));
        System.out.println("At Position 2: " + stack.peekAtPosition(2));
        System.out.println("At Position 3: " + stack.peekAtPosition(3));
        System.out.println("At Position 4: " + stack.peekAtPosition(4));
        System.out.println("At Position 5: " + stack.peekAtPosition(5));
        System.out.println("At Position 6: " + stack.peekAtPosition(6));
        
        System.out.println("Popped Element: " + stack.pop());

        System.out.println("Top Element: " + stack.peek());
        //stack.display();

        System.out.println("Popped Element: " + stack.pop());
        System.out.println("Popped Element: " + stack.pop());
        System.out.println("Popped Element: " + stack.pop());
        System.out.println("Popped Element: " + stack.pop());

        stack.display();
        System.out.println("Is Empty: " + stack.isEmpty());
        System.out.println(stack.pop());
        System.out.println(stack.peek());


    }
}
