class Solution {
    public String longestCommonPrefix(String[] arr) {

        if(arr==null || arr.length==0)
        {
            return "";
        }

        StringBuilder ans= new StringBuilder();
        char present;

        for(int i=0; i<arr[0].length(); i++)
        {
            present = arr[0].charAt(i);

            for(int j=1; j<arr.length; j++)
            {
                if(i < arr[j].length() && present == arr[j].charAt(i))
                {
                    continue;  // This string matches at position i, check next string
                }
                else
                {
                    return ans.toString();  // Mismatch or string too short, stop
                }
            }            
            ans.append(present);
        }
        return ans.toString();
        
    }
}
