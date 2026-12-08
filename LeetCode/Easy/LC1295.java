package LeetCode.Easy;

public class LC1295 
{
    public int findEvenDigitNums(int nums[])
    {
        int evenCount = 0;
        int digiCount = 0;
        
        for(int i=0; i<nums.length; i++)
        {
            int temp = nums[i];

            while(temp > 0)
            {
                digiCount++;
                temp = temp / 10;
            }

            if(digiCount % 2 == 0)
            {
                evenCount++;
            }
            digiCount = 0;
        }
        return evenCount;
    }
}
