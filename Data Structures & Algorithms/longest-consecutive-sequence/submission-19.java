//Input: Given an integer array nums
// Return the length of the longest consecutive sequence appearing in the array
// a sequence where each element is exactly greater by 1 than the previous element, is known as a consecutive sequence. The elements doesnt have to be consecutive in the original array
// So traversing each element in the array and then trying to build multiple consecutive sequences, and then getting the longest length that we can find. 
// We will utilise a nested loop approach, through the outer loop, we visit each element from the array and try to make the longest consec sequence for each element as the first element of their respective sequences
// Outer loop picks the first element of the current sequence
// Through the inner loop, we keep building the sequence, for each consecutive element visited.
// Then finally, we compare the current sequence length with previous length, and choose the greater length as our max length, by the time we build all sequences we will already have the max length. 
class Solution {
    public int longestConsecutive(int[] nums) {
        // int maxLength = 0;

        // for(int i=0; i<nums.length; i++){
        //     int length = 1; // starting element of the current sequence
        //     // We need to retravel the whole array for each time a consecutive element is found. for that we will also have a while loop to retravel our inner for loop
        //     boolean found = true;
        //     int curr = nums[i];
        //     while(found){
        //         found = false;
        //         for(int j=0; j<nums.length; j++){
        //             if(nums[j] == curr + 1){
        //                 length++;
        //                 found = true;
        //                 curr = nums[j];
        //             }
        //         }
        //     }
        //     maxLength = Math.max(maxLength, length);
        // }
        // return maxLength;
        // Brute force approach: Takes O(n^3) time. 
        // To avoid creating duplicate sequences for duplicate elements exisiting in the array, we first copy the elements from the array into our hash set. 
        // Also, we will only build sequences if we know for sure that the current selected element is actually the first element in its respective sequence. We do this by checking if curr - 1 exists in the set or not. 
        Set<Integer> set = new HashSet<>();
        int maxLength = 0;
        for(int num: nums){
            set.add(num);
        }
        for(int num: nums){
            int curr = num;
            if(!set.contains(curr - 1)){
                int length = 1;
                while(set.contains(curr + length)){
                  length++;  
                }
                maxLength = Math.max(maxLength, length);
            }
        }

        return maxLength;
    }
}
