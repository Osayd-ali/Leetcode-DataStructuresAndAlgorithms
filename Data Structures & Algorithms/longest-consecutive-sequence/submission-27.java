// Understand the problem statement, the input and output formats
// the computation on the input data structure 
// the algorithm that needs to be implemented 
// finally the thought process. 
//Input: we are given an integer array numns
// return the length of the longest consecutive sequence that can be formed. 
// return an integer
// a consecutive sequence means, every coming element is greater than previous element exactly by 1. the elements do not have to be in consecutive order in the original array
// Brute force algorithm: 
// Try to form a consecutive sequence for every element of the array as the starting element of their respective sequence. 
// Compare the lengths of all consecutive sequences formed and retrieve the sequence with the max length 
// Store the max length in a max reference 
// finally return the max value 
// we are not exactly trying to find the actual length of the consecutive sequence, as we are not necessarily storing those sequences in an in memory data structure
// for every element of the original array we visit, we just keep building the streak for the current element and the next consecutive elements that can be formed in this sequence 
// finally we compare all the streaks and get the max possible streak that was found
class Solution {
    public int longestConsecutive(int[] nums) {

        // int longest = 0;

        // // we visit each element of the original array 
        // for(int i=0; i<nums.length; i++){
        //     // we need to have keep revisiting the array from the start everytime we are looking for the next greater element, that's why we should have a while loop to retraverse the array from the beginning
        //     boolean found = true;
        //     // reference to point the current element in our imaginary sequence, so we explore the next possible greater value in the coming iterations
        //     int curr = nums[i];
        //     int streak = 1;
        //     while(found){
        //         found = false;
        //         for(int j=0; j<nums.length; j++){
        //             if(nums[j] == curr + 1){
        //                 found = true;
        //                 curr = nums[j];
        //                 streak++;
        //             }
        //         }
        //     }
        //     longest = Math.max(longest, streak);
        // }

        // return longest;
        // This is too slow, it takes around O(n * n * n) running time complexity. 
        // How can we do this in O(n) time
        // we are supposed to create consecutive sequences, but in the old process some duplicate sequences were considered multiple times. This can be eradicated when we know for sure if the current visited element is actually the starting element of their respective sequence. 
        // so we only consider building sequences, when we know that the current element is the starting element of its sequence
        // we first store all of the element from the input array into a hash set, so it stores only unique elements
        // when we visit num, we then check if num - 1 exists in the set or not, if it doesn't then we can actually start building a sequence for the current element, and then as long as we are finding the next greater element by 1 in the sequence, we keep increasing our streak
        // then for every sequence's streak computed, we compare it with max streak and update our longest streak
        // total time complexity for this would just be O(n) time but more space as we are using a hashset
        Set<Integer> set = new HashSet<>();

        int longest = 0; 

        for(int num: nums){
            set.add(num);
        }

        for(int num: set){
            if(!set.contains(num - 1)){
                int streak = 1;
                while(set.contains(num + streak)){
                    streak++;
                }
                longest = Math.max(longest, streak);
            }
        }
        return longest;
    }
}
