//Input: An integer array nums
// Find the longest consecutive sequence of elements within the array, and return its length
// consecutive sequence means every element is exactly 1 greater than the previous element
// The elements do not have to be consecutive in the original array
// Brute force algorithm
// Make a consecutive sequence for every element of the array as the starting element of their respective sequence
// Then for each consecutive sequence computed, compare its length with other sequences and get the max length
// Return the length
// We will use a nested loop approach
// Through an outer for loop, we visit each element of the array
// now we initialise our streak with 1, and start making sequences for each current element
// Through some inner loop, we would be exploring consecutive values increasing by 1, and incrementing our streak as long as we are finding consecutive elements
// Using the inner for loop, we keep building sequences. But just an inner for loop isnt enough, because, for every consectuive element found, to explore the next consectuive element we would need to restart exploring from the beginning, so we break from the logic when consecutive element found, then re enter loop. 
// We do this through a while loop. 
class Solution {
    public int longestConsecutive(int[] nums) {
    //   int maxLength = 0;
    //   for(int i=0; i<nums.length; i++){
    //     int streak = 1;
    //     boolean found = true;
    //     int curr = nums[i];
    //     while(found){
    //         found = false;
    //         //now start looking for the next greater element by 1
    //         // when we have found the next greater element in the sequence we make it curr, and move on to look for next greater element
    //         for(int j=0; j<nums.length; j++){
    //             if(nums[j] == curr + 1){
    //                 streak++;
    //                 found = true;
    //                 curr = nums[j];
    //                 break;
    //             }
    //         }
    //     }
    //     maxLength = Math.max(maxLength, streak);
    //   }
    //   return maxLength;
    // To avoid duplicates, we store all the elements into a set.
    // Instead of recomputing duplicate sequences when we are making sequences for every element of the array as the starting element of the sequence. We only start making consecutive sequences for elements, when we know for sure that the element is the starting element of the sequence. How do we know that? if there is no element that is less than 1 than the current selected element in the set, then the current element for sure is the starting element of the sequence. 
    // When actually building the sequence and looking for the next greater element
    // we just check if the set contains next consecutive elements greater by 1 and then keep increasing our streak
    Set<Integer> set = new HashSet<>();
    for(int num: nums){
        set.add(num);
    }
    int longest = 0;

    for(int num: nums){
        if(!set.contains(num - 1)){
            int length = 1;
            while(set.contains(num + length)){
                length++;
            }
            longest = Math.max(longest, length);
        }
    }

    return longest;
    }
}
