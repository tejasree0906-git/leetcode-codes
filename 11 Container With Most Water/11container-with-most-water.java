class Solution {
    public int maxArea(int[] height) {
        int hei,breadth,currarea;
        int maxarea=0;
        int lp=0;
        int rp=height.length-1;

        while(lp<rp)
        {
            hei=Math.min(height[lp],height[rp]);
            breadth=rp-lp;
            currarea=hei*breadth;
            maxarea=Math.max(currarea, maxarea);

            if(height[lp]<height[rp])
             lp++;
            else
            rp--;


        }
        return maxarea;
    }
}