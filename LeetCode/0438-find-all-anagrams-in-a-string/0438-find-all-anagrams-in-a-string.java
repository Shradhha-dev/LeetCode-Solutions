class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> result=new ArrayList<>();

        if(p.length()>s.length())
        {
            return result;
        }

        int freqs[]=new int[26];
        int freqp[]=new int[26];

        for(int i=0;i<p.length();i++)
        {
            freqs[s.charAt(i)-'a']++;
            freqp[p.charAt(i)-'a']++;
        }

        if(Arrays.equals(freqs,freqp))
        {
            result.add(0);
        }
        
        for(int i=p.length();i<s.length();i++)
        {
            freqs[s.charAt(i)-'a']++;

            freqs[s.charAt(i-p.length())-'a']--;


            if(Arrays.equals(freqs,freqp))
            {
                result.add(i-p.length()+1);
            }
        }
        return result;
        
    }
}