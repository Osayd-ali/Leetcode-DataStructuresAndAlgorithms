// Input: Given an array of integers, return an array containing product of all integers except the self index
// so in our output array, the element at each index represents the product of all other elements from the original array except the currend index element in the original array
// {3,5,7,9,11}
// Output array -> {(5*7*9*11), (3*7*9*11), (3*5*9*11), (3*5*7*11), (3*5*7*9)}
// so first we initialise our output array the same size as original array
// we will have a product counter that will eventually build the product for each index in the output array
// We will utilise a nested loop approach here,
// through the outer loop we select the index whose product is supposed to be calculated
// throguh the inner loop, we linearly traverse and visit each element in the original array and keep building the product by multiplying every element visited. We skip the element at current index so as to not include it into our product for that index, this can be done using a continue keyword to skip current iteration and go to the next one
// the time complexity for this approach would be O(n*n) times, as we are traversing the array exponentially twice. 
// product reference will be declared inside the outer loop, as it resets for every index iteration. 
class Solution {
    public int[] productExceptSelf(int[] nums) {

        // int[] result = new int[nums.length];

        // for(int i=0; i<nums.length; i++){
        //     int product = 1;
        //     for(int j=0; j<nums.length; j++){
        //         if(i == j){
        //             continue;
        //         }
        //         product = product * nums[j];
        //     }
        //     result[i] = product;
        // }

        // return result;

        //Optimized approach
        // we will utilise a prefix and a suffix array approach
        // in a prefix array, we build the product for the elements coming on the left hand side of each index
        // in a suffix array, we build the product for the elements coming on the right hand side of each index
        // finally, the output array will be the product of elements in the prefix and suffix arrays. 

        // for prefix array, the first element will default to 1, as in our original array there is no element coming before the first index. 
        // how do we calculate the left hand side product for each index?
        int[] pref = new int[nums.length];
        int[] suff = new int[nums.length];
        int[] output = new int[nums.length];

        pref[0] = 1;

        for(int i=1; i<nums.length; i++){
            pref[i] = nums[i-1] * pref[i-1];
        }
        // for suffix array, the last element will default to 1, as in our original array there is no element coming after the last index. 
        suff[nums.length - 1] = 1;

        for(int i=nums.length - 2; i>=0; i--){
            suff[i] = nums[i+1] * suff[i+1];
        }

        for(int i=0; i<nums.length; i++){
            output[i] = pref[i] * suff[i];
        }

        return output;
    }
}  
