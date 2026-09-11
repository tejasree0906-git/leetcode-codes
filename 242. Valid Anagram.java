class Solution {
    public boolean isAnagram(String s1, String s2) {

        if(s1.length()!=s2.length())
        {
            return false;

        }
         int count_1[]= new int[26];
         int count_2[]=new int[26];

         for(char c: s1.toCharArray())
         {
            int index=(int)c-(int)'a';
            count_1[index]++;

         }
          for(char c: s2.toCharArray())
         {
            int index=(int)c-(int)'a';
            count_2[index]++;

         }

         for(int i=0;i<26;i++)
         {
            if(count_1[i]==count_2[i])
            {
                continue;
            }
            else if(count_1[i]!=count_2[i])
            {
                return false;
            }
         }
         return true;


        
    }
}
