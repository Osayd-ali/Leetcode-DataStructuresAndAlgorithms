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
        // for(int i=0; i<nums.length; i++){
        //     for(int j=i+1; j<nums.length; j++){
        //         if(nums[i] + nums[j] == target){
        //             return new int[]{i,j};
        //         }
        //     }
        // }
        // return new int[]{-1,-1};
        // Time complexity of the above approach would be O(n*n) which is really slow 
        // slightly optimal approach
        // Two sum input array is sorted
        // we can use a convergent two pointer approach, if the array is sorted
        // but we cannot directly sort the input array, as the order of indices and elements have to be maintained. So we make a 2 dimensional representation of the input array where the 0th column will take in the element and the 1st column will take in the index associated with it. 
        // we then sort this array and apply convergent two pointer approach, we left pointer will look for the first element of our two sum pair, and the right pointer will look for the second element of two sum. We then only change the directions of left and right pointer by comparing the two sum to the target. if sum is less than target, then we increment the left pointer to make the sum bigger. If the sum if greater than target, then we decrement the right pointer to make the sum smaller. 
        // int[][] arr = new int[nums.length][2];

        // // fill in our 2 d array 
        // for(int i=0; i<nums.length; i++){
        //     arr[i][0] = nums[i];
        //     arr[i][1] = i;
        // }

        // // Sort the array based on first column
        // Arrays.sort(arr, Comparator.comparingInt(a -> a[0]));

        // int left = 0;
        // int right = nums.length - 1;

        // while(left < right){
        //     int sum = arr[left][0] + arr[right][0];

        //     if(sum == target){ // return the min index first then the max index. 
        //         return new int[]{Math.min(arr[left][1], arr[right][1]), 
        //                         Math.max(arr[left][1], arr[right][1])};
        //     } else if(sum < target){
        //         left++;
        //     } else {
        //         right--;
        //     }
        // }
        // return new int[]{-1,-1};
        // Time complexity would be O(n log n), and more space complexity since we are creating a 2 d array during the running of the program. 
        
        //Most optimal approach
        // we can use a hash map two pass solution
        // we create a map of each element and their index associated 
        // then we linearly traverse our original array and visit each element
        // for each current iteration of array traversal, we check if the complement of the current element exists in the map or not. If it does, and its index is not the same as current index. then we have found our distinct two sum pair and we return their indices. 

        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i], i);
        }

        // linearly traverse array again
        for(int i=0; i<nums.length; i++){
            int diff = target - nums[i];

            if(map.containsKey(diff) && map.get(diff) != i){
                return new int[]{i, map.get(diff)};
            }
        }

        return new int[]{-1,-1};
    }
}
