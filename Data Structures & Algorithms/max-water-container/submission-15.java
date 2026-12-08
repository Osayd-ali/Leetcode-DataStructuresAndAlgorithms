//Input: Given an integer array heights, where each index represents the height of the i th bar. 
// You may choose any two bars to form a container. 
// Return the maximum amount of water a container can store. 
// amount of water can be calculated by the area of the container
// so basically, the shorter height * the width
// width = distance between the indices. 
// Brute force approach
// Try to calculate the area for all possible permutations of the pairs of bars existing in the heights array
// Then choose the maximum area that can be found  
class Solution {
    public int maxArea(int[] heights) {
        int maxArea = Integer.MIN_VALUE; 
        // Consider each possible pair of bar that can be formed in the heights array
        // for every bar visited through the outer index
        // we will try to pair it up will all the remaining bars coming after it, through the inner index
        // As we do this for every bar, we are essentially traversing the array O(n^2) times. 
        // for(int i=0; i<heights.length; i++){
        //     for(int j=i+1; j<heights.length; j++){
        //         int length = Math.min(heights[i], heights[j]);
        //         int width = j - i;
        //         maxArea = Math.max(maxArea, length * width);
        //     }
        // }
        // return maxArea;
        // A more optimized approach would be, 
        // To utilise a convergent two pointer approach
        // Even though the array is not sorted, which is what the pattern demands for
        // Using a convergent two pointer approach will give us a head start with choosing the maximum width when calculating area. All we have to care about is, 
        // to maximize our area, explore different heights. 
        // to condition to move our pointers is,
        // which ever height is smaller, that pointer must be moved. in order to move towards a greater height and therefore maximize our area. 
        int left = 0;
        int right = heights.length - 1;
        while(left < right){
            int width = right - left;
            int length = Math.min(heights[left], heights[right]);
            maxArea = Math.max(maxArea, length * width);
            if(heights[left] < heights[right]){
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}
