package LeetCode.Easy;

public class LC58 
{
    public int lastWordLength(String s)
    {
        int count = 0;

        int i = s.length() - 1;
        while(i >= 0 && s.charAt(i) == ' ')
        {
            i--;
        } 

        while(i >= 0 && s.charAt(i) != ' ')
        {
            count++;
            i--;
        }
        return count;
    }
}
