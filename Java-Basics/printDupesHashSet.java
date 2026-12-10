import java.util.HashSet;

public class printDupesHashSet 
{
    public void printDupes(int nums[])
    {
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> dupes = new HashSet<>();

        for(int i=0; i<nums.length; i++)
        {
            if(set.contains(nums[i]))
            {
                dupes.add(nums[i]);
            }
            else
            {
                set.add(nums[i]);
            }
        }
        System.out.println(dupes);
    }
}
