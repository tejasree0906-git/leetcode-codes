class Solution {
    public String reverseWords(String s) {
        s=s.strip();
        String words[]=s.split("\\ +");
        int length=words.length;
        String new_s="";
        for(int i=length-1;i>=0;i--)
        {
            String word=words[i];
            word=word.strip();
            new_s=new_s+word+" ";

        }
        new_s=new_s.strip();
        return new_s;
        
    } 
}