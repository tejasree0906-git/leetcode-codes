class Solution {
    public double findMaxAverage(int[] arr, int k) {
        int sum=0;
        int max_sum;
        for(int i=0;i<k;i++)
        {
            sum=sum+arr[i];
        }
        max_sum=sum;
        int startindex=0;
        int endindex=k;

        while(endindex<arr.length)
        {
            sum=sum-arr[startindex];
            sum=sum+arr[endindex];
            startindex++;
            endindex++;
            
            max_sum=Math.max(max_sum,sum);
        }
        return (double) max_sum/k;
        
    }
}