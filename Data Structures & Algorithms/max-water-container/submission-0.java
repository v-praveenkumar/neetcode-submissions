class Solution {
    public int maxArea(int[] heights) {
        int i=0,j=heights.length-1;
        int max=Integer.MIN_VALUE;
        while(i<j){
            int temp=Math.min(heights[i],heights[j]);
            temp = temp*(j - i);
            if(max<temp){
                max=temp;
            }
            if(heights[i]<=heights[j]){
                i++;
            }else{
                j--;
            }
        }
        return max;
    }
}
