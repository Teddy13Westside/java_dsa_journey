import java.util.Scanner;

public class ArmstrongNumber 
{
    public static void main(String[] args) 
    {
        System.out.println("Ente a Number: ");
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        int org = num;
        int arm = 0;

        while(num > 0)
        {
            int digit = num % 10;
            arm = arm + (digit * digit * digit);
            num = num / 10;
        }

        if(org == arm)
        {
            System.out.println("Armstrong Number");
        }
        else
        {
            System.out.println("Not an Armstrong Number");
        }

        sc.close();
    }
}
