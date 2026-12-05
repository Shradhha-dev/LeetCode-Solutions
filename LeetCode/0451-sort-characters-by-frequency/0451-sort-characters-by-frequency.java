class Solution {
    public String frequencySort(String s) {
        int freq[]=new int[128];

        for(int i=0;i<s.length();i++)
        {
            freq[s.charAt(i)]++;
        }
        StringBuilder sb=new StringBuilder();

        while(true)
        {
            int maxfreq=0;
            int maxChar=-1;

            for(int i=0;i<128;i++)
            {
                if(freq[i]>maxfreq){
                    maxfreq=freq[i];
                    maxChar=i;
                }
            }

            if(maxfreq==0)
            {
                break;
            }
            for(int i=0;i<maxfreq;i++)
            {
                sb.append((char)maxChar);
            }

            freq[maxChar]=0;
        }
        return sb.toString();
        
    }
}