class Solution 
{
    public String kthDistinct(String[] arr, int k) 
    {
        HashMap<String,Integer>M=new HashMap<>();
        for(String s:arr)M.put(s,M.getOrDefault(s,0)+1);
        int c=0;
        for(String s:arr)
        {
            if(M.get(s)==1)
            {
                c++;
                if(c==k)return s;
            }
        }
        return "";
    }
}