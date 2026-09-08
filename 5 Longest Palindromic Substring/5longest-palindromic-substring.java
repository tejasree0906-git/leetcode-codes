class Solution {
    public String longestPalindrome(String s) {
        int low, high;
        String result="";
        String palindrome;
        
        if(s.length()<=1)
        {
            return s;
        }

        for(int i=0;i<s.length();i++)
        {
            //odd
            low=i;
            high=i;
            while(low>=0 && high<s.length() && s.charAt(low)==s.charAt(high))
            {
                low--;
                high++;
            }
            palindrome=s.substring(low+1,high);
            if(palindrome.length()>result.length())
            {
                result=palindrome;
            }

            //even
            low=i-1;
            high=i;
            while(low>=0 && high<s.length() && s.charAt(low)==s.charAt(high))
            {
                low--;
                high++;
            }
            palindrome=s.substring(low+1,high);
            if(palindrome.length()>result.length())
            {
                result=palindrome;
            }
        }
        return result;
        
    }
}