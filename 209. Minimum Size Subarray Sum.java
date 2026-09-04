class Solution {
    public int minSubArrayLen(int target_sum, int[] arr) {
        
        int len = 0;
        int min_len = arr.length + 1;

        int sum = 0;

        int low = 0;
        int high = 0;

        while (high < arr.length) {
            sum = sum + arr[high];

            while (sum >= target_sum) {
                
                /* length formula explanation:
                        at this particular moment, 
                
                        the low will be the at the start of the window
                        the high will be at the last element of the window.
                    
                    so, high-low will result in one number less, so only we add +1 to the len,
                    so as to get the exact length of the window.
                    (once do this practically and check) */
            

                len = (high - low) + 1;
                min_len = Math.min(min_len, len);

                /*here, you are trying to reduce the size of the window and 
                check whether u can find the shortest subarray having sum>=target*/
                
                sum = sum - arr[low];
                low++;

            }
            //important: you have to increment high before u go to the next iteration!
            
            high++;
        }
        if (min_len == (arr.length + 1))
            return 0;

        return min_len;
    }
}
