class Solution {
    public static int maxArea(int[] heights) {
        int l=0,r=heights.length-1;
        int maxa=0;
        while(l < r){
            int w = r-l;
            int h = Math.min(heights[l],heights[r]);
            int curr = w*h;
             maxa = Math.max(maxa,curr);
            if(heights[l] < heights[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return maxa;
}
}