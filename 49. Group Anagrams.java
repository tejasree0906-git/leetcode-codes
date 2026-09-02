class Solution {
    public List<List<String>> groupAnagrams(String[] arr) {
        if (arr==null || arr.length==0)
        return new ArrayList<>();

        HashMap<String,ArrayList<String>> frequencyMap=new HashMap<>();

        for(String str: arr)
        {
            String frequencyString=frequencyMap(str);

            if(frequencyMap.containsKey(frequencyString))
            {
                frequencyMap.get(frequencyString).add(str);
                
            }
            else
            {
                 ArrayList<String> list=new ArrayList<>();
                 list.add(str);
                 frequencyMap.put(frequencyString,list);
            }
        }
        return new ArrayList<>(frequencyMap.values());   
    }

    public String frequencyMap(String str)
    {
        int count[]=new int[26];
        for(char c: str.toCharArray())
        {
            count[c-'a']++;

        }
        StringBuilder frequencyString= new StringBuilder("");
        char c='a';

        for(int i=0;i<26;i++)
        {
             frequencyString.append(c);
              frequencyString.append(count[i]);
              c++;
        }
        return  frequencyString.toString();
    }
}
