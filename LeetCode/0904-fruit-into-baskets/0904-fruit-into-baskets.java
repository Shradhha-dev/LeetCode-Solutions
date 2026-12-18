class Solution {
    public int totalFruit(int[] fruits) {

        int left=0;
        int maxLen=0;

        HashMap<Integer,Integer> hs=new HashMap<>();

        for(int right=0;right<fruits.length;right++)
        {
            hs.put(fruits[right],hs.getOrDefault(fruits[right],0)+1);


            while(hs.size()>2)
            {
                int fruit=fruits[left];

                hs.put(fruit,hs.get(fruit)-1);
            

            if(hs.get(fruit)==0)
            {
                hs.remove(fruit);
            }

    
            left++;
        }

            maxLen=Math.max(maxLen,right-left+1);

        }
        return maxLen;
        
    }
}