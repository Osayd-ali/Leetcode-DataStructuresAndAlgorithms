//Input: Given an integer array nums,
// Return true if any value appears more than once, basically if the array has duplicates then return true 
// Brute force approach:
// We implemented a nested loop approach
// The outer loop selects one element
// Through the inner loop we explore all the remaining elements coming after it, and check for the equality of  the current inner loop element and outer loop's selected element, if both are equal then return true.
class Solution {
    public boolean hasDuplicate(int[] nums) {
        for(int i=0; i<nums.length; i++){
            for(int j=i+1; j<nums.length; j++){
                if(nums[i] == nums[j]){
                    return true;
                }
            }
        }
        return false;
    }
}