//Input: Given an input array nums
// return a boolean expression, true if the array contains a duplicate,
// false otherwise
// Algorithm:
// Brute force, use a nested loop approach
// Through the outer loop we visit one element at a time
// through the inner loop, we visit each element coming after outer loop's selected element and check if the current inner loop element is equal to the current outer loop element
// if they are equal, then duplicate exists and return true
// else return false. 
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