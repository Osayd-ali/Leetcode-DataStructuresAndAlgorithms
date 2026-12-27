//Input: Given an integer array nums and a target 
// return the indices of two elements that sum up to the target
// these indices should not be equal, i.e. do not return the same element occuring in a position twice 
// the most brute force approach would be, 
// use a nested loop
// through the outer loop, we explore the first element of our two sum pair
// through the inner loop, we visit every element coming after the outer loop's selected element to look for the second element in our two sum pair. 
// finally we check if the current elements in both the loops sum up to the target
// if they do, then we return the indices
class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i=0; i<nums.length; i++){
            for(int j=i+1; j<nums.length; j++){
                if(nums[i] + nums[j] == target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }
}
