class Solution 
{
    public int secondHighest(String s) 
    {
        int max=-1,smax=-1;
        for(char ch:s.toCharArray())
        {
            if(Character.isDigit(ch))
            {
                int d=ch-'0';
                if(max==-1)max=d;
                else if(max>d)
                {
                    smax=Math.max(smax,d);
                }
                else if(max<d)
                {
                    smax=max;
                    max=d;
                }
            }
        }
        return smax;
    }
}