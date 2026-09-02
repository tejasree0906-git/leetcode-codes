class Solution {
    public int maxProfit(int[] arr) {
        
        int bestbuyprice=arr[0];
        int maxprofit=0;
        int currprofit=0;

        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>bestbuyprice)
            {
                currprofit=arr[i]-bestbuyprice;
                if(currprofit>maxprofit)
                {
                    maxprofit=currprofit;
                }
            }
            if(arr[i]<bestbuyprice)
            {
                bestbuyprice=arr[i];
            }
        }
        return maxprofit;
        
    }
}
