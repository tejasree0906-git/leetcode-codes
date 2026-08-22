class Solution {
    public int pivotIndex(int[] arr) {
        int n=arr.length;
        int leftsum[]=new int[n];
        int rightsum[]=new int[n];
        int index[]=new int[n];
        int k=0;
        index[0]=-1;

        leftsum[0]=0;
        for(int i=1;i<n;i++)
        {
            leftsum[i]=leftsum[i-1]+arr[i-1];
        }

         rightsum[n-1]=0;
        for(int i=n-2;i>=0;i--)
        {
             rightsum[i]=rightsum[i+1]+arr[i+1];
        }

        for(int i=0;i<n;i++)
        {
            if(leftsum[i]==rightsum[i])
            {
               index[k++]=i;
            }
        }
        
        return index[0];

        
    }
}