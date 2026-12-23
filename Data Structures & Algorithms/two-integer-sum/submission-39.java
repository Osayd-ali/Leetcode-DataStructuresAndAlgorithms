//Input: an array of integers nums
// and an integer target
// {3,5,7,9,11} and target = 20
// Return the indices of a pair of integers that sum up to the target
// algorithm?
// for brute force, we will implement a nested loop approach
// the outer loop will look for the first element of the two sum pair, through the inner loop we visit each element coming after the outer loop's selected element and look for the second element of our two sum pair
// if the sum of current inner loop element and current outer loop element sums up to the target, then we return the current indices and stop the program, since we are only supposed to look for one distinct pair
// the time complexity of this approach would be O(n^2). 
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
