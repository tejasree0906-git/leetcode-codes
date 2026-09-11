class Solution {
    public void setZeroes(int[][] arr) {
        int n=arr.length;
        int m=arr[0].length;

        int rt[]=new int[n];
        int ct[]=new int[m];

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(arr[i][j]==0)
                {
                    rt[i]=-1;
                    ct[j]=-1;

                }
            }
        }

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(rt[i]==-1 || ct[j]==-1)
                {
                    arr[i][j]=0;

                }
            }
        }
        
    }
}
