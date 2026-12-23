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
        // for(int i=0; i<nums.length; i++){
        //     for(int j=i+1; j<nums.length; j++){
        //         if(nums[i] + nums[j] == target){
        //             return new int[]{i,j};
        //         }
        //     }
        // }
        // return new int[]{-1,-1};

        //Slightly optimal approach
        // we will utilise a convergent two pointer approach
        // for that we would need a sorted version of the input array, but we cannot directly sort the input array since we need to maintain the order of indices associated with the elements. 
        // we will make a 2 dimensional array that will store elements from the original array and the index associated with each element. 
        // now we sort this 2 dimensional array and apply convergent two pointer approach to it
        // left pointer will look for the first element of our two sum pair
        // right pointer will look for the second element of our two sum pair
        // what would be the condition for changing our pointers?
        // if the sum is less than target, increment left pointer so we can make our sum bigger
        // if sum is greater than target, decrement right pointer so we can make our sum smaller
        // if sum equal to target, return the indices pointed left and right pointer, min index first and then max index
        // int[][] arr = new int[nums.length][2];

        // // fill in each row, first column will take in the element, second column will take in the index
        // for(int i=0; i<nums.length; i++){
        //     arr[i][0] = nums[i];
        //     arr[i][1] = i;
        // }

        // // Now sort the array using comparator
        // Arrays.sort(arr, Comparator.comparingInt(a -> a[0]));

        // // apply convergent two pointer approach
        // int left = 0; 
        // int right = arr.length - 1;

        // while(left < right){
        //     int sum = arr[left][0] + arr[right][0];
        //     if(sum == target){
        //         return new int[] {Math.min(arr[left][1], arr[right][1]), 
        //                           Math.max(arr[left][1], arr[right][1])};
        //     } else if(sum < target){
        //         left++;
        //     } else {
        //         right--;
        //     }
        // }

        // return new int[]{-1,-1};

        // Fully optimised approach 
        // hashmap two pass solution
        // make a map of each element as key and its index associated as value
        // linearly traverse our original array
        // for each current element visited check if the complement of current element and target exists in the map and its not the same as current element index. if it does then return the compliment's index and current element's index. 

        Map<Integer, Integer> map = new HashMap<>();

        // fill in our hash map 
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], i);
        }

        // traverse our original array again
        for(int i=0; i<nums.length; i++){
            int diff = target - nums[i];

            if(map.containsKey(diff) && map.get(diff) != i){
                return new int[]{i, map.get(diff)};
            }
        }
        return new int[]{-1,-1};
    }
}
