// Input: Given an integer array nums, and a target
// return the indices of two integers that sum up to the target
// {3,5,7,9,11} -> target = 16
// We utilise a nested loop approach
// The outer loop looks for the first element of our two sum pair
// Through the inner loop, we visit all the remaining elements coming after the outer loop's selected element and check if the sum pair (current inner loop element + current outer loop element) is equal to target, if it is then we return the current indices i, j
// if not, then we explore all the remaining elements inside the inner loop through j, then increment i and repeat the same algorithm
// This way we are traversing the input array twice n times. n times through the outer loop, and n times in inner loop for each outer loop's iteration. so O(n^2) time complexity
class Solution {
    public int[] twoSum(int[] nums, int target) {
       for(int i=0; i<nums.length; i++){
        for(int j=i+1; j<nums.length; j++){
            int sum = nums[i] + nums[j];
            if(sum == target){
                return new int[]{i,j};
            }
        }
       }
       return new int[]{-1,-1};
    }
}
