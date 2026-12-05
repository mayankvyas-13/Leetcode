class Solution {
    public int maxArea(int[] height) {
        int maxArea = Integer.MIN_VALUE;
        int minHeight = 0;
        int start = 0;
        int end = height.length - 1;
        while(start<end){
        minHeight = Math.min(height[start],height[end]);
        int width = end - start;
        int currArea = minHeight * width;
        maxArea = Math.max(currArea,maxArea);
        if(height[start]<height[end]){
            start++;
        }
        else end--;
        }
    return maxArea;
    }
}