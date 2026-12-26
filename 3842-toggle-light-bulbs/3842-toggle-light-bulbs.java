class Solution 
{
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) 
    {
        boolean[] arr=new boolean[100];
        for(int i:bulbs)
        {
            arr[i-1]=!arr[i-1];
        }
        List<Integer>L=new ArrayList<>();
        for(int i=0;i<100;i++)
        {
            if(arr[i])L.add(i+1);
        }
        return L;
    }
}