import java.util.Scanner;

public class GCD 
{
    static int bruteForceGCD(int a, int b)
    {
        int gcd = 0;
        for(int i=1; i<=a; i++)
        {
            if(a%i == 0 && b%i==0)
            {
                gcd = i;
            }
        }
        return gcd;
    }
    static int euclidianGCD(int a, int b)
    {
        while(b != 0)
        {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }
    public static void main(String[] args) 
    {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers: ");

        int a = sc.nextInt();
        int b = sc.nextInt();

        
       
        System.out.println(bruteForceGCD(a, b));

        System.out.println("--------");
        System.out.println(euclidianGCD(a, b));
        sc.close();
    }    
}
