class Solution {

    public boolean findays(int[] weigths,int days,int capacity)
    {
        int day=1;
        int load=0;

        for(int weight:weigths)
        {
            if(load+weight>capacity)
            {
                day=day+1;
                load=weight;
            }
            else
            {
                load+=weight;
            }
        }
        return day<=days;
    }
    public int shipWithinDays(int[] weights, int days) 
    {
        int low=0;
        int high=0;

        for(int weight:weights)
        {
            low=Math.max(low,weight);
            high+=weight;
        }
        int ans=high;

        while(low<=high)
        {
            int mid=low+(high-low)/2;
        if(findays(weights,days,mid))
        {
            ans=mid;
            high=mid-1;
        }
        else
        {
            low=mid+1;
        }
        }
        return ans;
    }
}