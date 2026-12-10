package LeetCode.Easy;
import java.util.HashSet;

public class LC01hashSet 
{
    public boolean twoSum(int nums[], int target)
    {
        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<nums.length; i++)
        {
            int difference = target - nums[i];

            if(set.contains(difference))
            {
                return true;
            }

            set.add(nums[i]);
        }
        return false;
    }
}
