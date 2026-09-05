class Solution {
    public int totalFruit(int[] arr) {

    int low = 0, high = 0;
    int maxTotal = 0, total = 0;

    // D has the no. of distinct char in substring i.e. types of fruits
    int D = 0;

    //A hashmap is used to keep track of the distict characters and their counts.
    Map<Integer, Integer> map = new HashMap<>();

    //traversing the arr, sliding window starts
    while (high < arr.length) {

        // Step 1: add the new character into the hashmap---expanding the window
        if (map.containsKey(arr[high])) {
            map.put(arr[high], map.get(arr[high]) + 1);
        } else {
            map.put(arr[high], 1);
        }
        D = map.size();
        
        // Step 2: make sure there are <=2 distinct characters (refer note tab) only, 
        while (D > 2) {
            if (map.containsKey(arr[low])) {
                map.put(arr[low], map.get(arr[low]) - 1);
            }
            if (map.get(arr[low]) == 0) {
                map.remove(arr[low]);
            }
            D = map.size();
            low++;
        }
        
        /*once we make sure that there is exactly <=2 DISTINCT characters:
            we have to count the total no. of characters in the substring/window
            (as we want the max. no. of fruits) */
        total = high - low + 1;
        //once we find the total, we have to compare it with the maxtotal.
        maxTotal = Math.max(maxTotal, total);
        
        //increemnting the value of high
        high++;
    }
    return maxTotal;
    }
}
