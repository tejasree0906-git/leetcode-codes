class Solution {
    public String minWindow(String s, String t) {
        
        int[] mapS=new int[256];
        int[] mapT=new int[256];

        
        for(char c:t.toCharArray())
        {
            mapT[(int)c]++;
        }

        int low=0;
        int high=0;
        int len=0;
        int min_len=s.length()+1;
        int min_start_index=-1;

        
        while(high<s.length())
        {
            mapS[(int)s.charAt(high)]++;

            while(ifmatchfound(mapS,mapT))
            {
                len=(high-low)+1;
                if(len<min_len)
                {
                    min_len=len;
                    min_start_index=low;
                }

                mapS[(int)s.charAt(low)]--;
                low++;
            }
            high++;
        }
        if (min_len==s.length()+1)
        {
            return "";
        }
        return s.substring(min_start_index,min_start_index+min_len);
    }

    public boolean ifmatchfound(int[] mapS, int[] mapT)
    {
        for(int i=0;i<256;i++)
        {
            if(mapS[i]>=mapT[i])
            {
                continue;
            }
            else 
            {
                return false;
            }
        }
        return true;
    }
}