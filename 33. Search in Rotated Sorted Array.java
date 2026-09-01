class Solution {
    public int search(int[] arr, int target) {
        int l=0;
        int u=arr.length-1;
        int mid;
        while(l<=u)
        {
            mid=(l+u)/2;
            if(arr[mid]==target)
            {
                return mid;
            }
            if(arr[l]<=arr[mid])
            {
                if(target>=arr[l] && target<=arr[mid])
                {
                    u=mid-1;
                }
                else{
                    l=mid+1;
                }
            }
            else{
                if (target>=arr[mid] && target<=arr[u])
                {
                    l=mid+1;
                }
                else{
                    u=mid-1;
                }
            }



        }
        return -1;
        
    }
}
