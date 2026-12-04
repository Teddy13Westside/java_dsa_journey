import java.util.Scanner;

public class PrimeNumber 
{
    public static void main(String[] args) 
    {
        System.out.println("Enter a number: ");
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        boolean isPrime = true;

        if(number < 2)
        {
            isPrime = false;
        }
        else
        {
            for(int i=2; i <= number/2; i++)
            {
                if(number % i == 0)
                {
                    isPrime = false;
                    break;
                }
            }
        }

        if(isPrime)
        {
            System.out.println(number+" is a Prime Number");
        }
        else
        {
            System.out.println(number+" not a Prime Number");
        }

        sc.close();
    }
}
