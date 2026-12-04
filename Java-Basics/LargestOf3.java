import java.util.Scanner;

public class LargestOf3 
{
    public static void main(String[] args) 
    {
        System.out.println("Enter the Numbers: ");
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt(); 

        int largest;
        if(a>b && a>c)
        {
            largest = a;
        }
        else if(b>c)
        {
            largest = b;
        }
        else
        {
            largest = c;
        }
        sc.close();

        System.out.println("Largest Number is: " + largest);
    }
}
