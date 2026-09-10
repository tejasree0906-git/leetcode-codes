class Solution {
    public int[][] merge(int[][] arr) {
        if(arr==null||arr.length==0)
        {
            return new int[0][];
        }

        ArrayList<int[]> result=new ArrayList<>();

        Arrays.sort(arr,(a,b)->a[0]-b[0]);

        int s=arr[0][0];
        int e=arr[0][1];

        for(int[] i: arr)
        {
            if(i[0]<=e)
            {
                e=Math.max(e,i[1]);
            }

            else
            {
                result.add(new int[] {s,e});
                s=i[0];
                e=i[1];

            }
        

        }
        result.add(new int[] {s,e});
        
        return result.toArray(new int[0][]);


        
    }
}
