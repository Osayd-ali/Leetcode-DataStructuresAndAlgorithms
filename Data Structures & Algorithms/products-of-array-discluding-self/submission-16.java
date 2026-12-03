//Input: Given an integer array nums
// Return an output array, where each element in output array is the product of all elements from the original array except for the self index element. 
// Brute force approach would be:
// use a nested loop, outer loop visits each index of the original array
// Inner loop will be used to build the product for the outer loop's visited index
// We skip the element at the current index pointed by both i and j, while building the product 
// This will happen in O(n^2) time
class Solution {
    public int[] productExceptSelf(int[] nums) {
    //    int[] output = new int[nums.length];

    //    for(int i=0; i<nums.length; i++){
    //     int product = 1;
    //     for(int j=0; j<nums.length; j++){
    //         if(i == j){ // dont include this element into our product
    //             continue;
    //         }
    //         product *= nums[j];
    //     }
    //     output[i] = product;
    //    }

    //    return output;
    // Instead of taking O(n^2) time, we can do this in O(n) time but with more memory. 
    // We can utilise a prefix suffix array approach
    // Prefix array will hold the product of all elements coming before the selected index for each index
    // Suffix array will hold the product of all elements coming after the selected index for each index
    // The result array would just be, the product of prefix and suffix arrays
    int[] pref = new int[nums.length];
    int[] suff = new int[nums.length];
    int[] result = new int[nums.length];
    // for our prefix array, the first element would be 1, as there is nothing coming before the first index of the original array
    pref[0] = 1;
    // How do we calculate the prefix product for each index?
    for(int i=1; i<nums.length; i++){
        pref[i] = nums[i-1] * pref[i-1];
    }
    suff[nums.length-1] = 1;
    // suff[i] = nums[i+1] * suff[i+1];
    for(int i=nums.length-2; i>=0; i--){
        suff[i] = nums[i+1] * suff[i+1];
    }

    for(int i=0; i<nums.length; i++){
        result[i] = pref[i] * suff[i];
    }

    return result;
    }
}  
