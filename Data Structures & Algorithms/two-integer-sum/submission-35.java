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
    //    for(int i=0; i<nums.length; i++){
    //     for(int j=i+1; j<nums.length; j++){
    //         int sum = nums[i] + nums[j];
    //         if(sum == target){
    //             return new int[]{i,j};
    //         }
    //     }
    //    }
    //    return new int[]{-1,-1};
    // Slightly optimal approach
    // We can utilise a convergent two pointer approach for the sorted equivalent of the input array
    // We cannot just directly sort the input array, as we need to maintain the order of indexes and their associated elements, so we create a 2 dimensional equivalent of the input array where the 0th column will take in the elements from the original array and then the 1st column will take in the index associated with element. 
        // Then we sort this 2 dimensional array and apply convergent two pointer approach
        // int[][] arr = new int[nums.length][2];
        // // fill in our 2 dimensional array 
        // for(int i = 0; i<nums.length; i++){
        //     arr[i][0] = nums[i];
        //     arr[i][1] = i;
        // }
        // // Now sort the 2 d array based off 0th column elements
        // Arrays.sort(arr, Comparator.comparingInt(a -> a[0]));
        // // Now apply convergent two pointer algorithm 
        // int left = 0;
        // int right = nums.length - 1;
        // while(left < right){
        //     int sum = arr[left][0] + arr[right][0];
        //     if(sum == target){
        //         // return min index first, then max index 
        //         return new int[]{Math.min(arr[left][1], arr[right][1]), 
        //                         Math.max(arr[left][1], arr[right][1])};
        //     } else if(sum < target){
        //         left++;
        //     } else {
        //         right--;
        //     }
        // }
        // return new int[]{-1,-1};
        // The most optimal approach
        // utilize a hashmap two pass solution
        // where we create a map, with element from the original array as key and its index as value
        // Once the map of element and their index is created, we traverse our original array and then look for the complement of the current element in our hashmap, if the complement exists and is not at the same position as current element, then we return the indices
        Map<Integer, Integer> map = new HashMap<>();
        // fill in our hashmap
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], i);
        }
        // Now traverse our original array and look up the complement of current element in the hashmap
        for(int i=0; i<nums.length; i++){
            int diff = target - nums[i];
            if(map.containsKey(diff) && map.get(diff) != i){
                return new int[]{i, map.get(diff)};
            }
        }
        return new int[]{-1,-1};
    }
}
