// Input: We are given an integer array nums
// Return a list of triplets whose sum is equal to 0. The triplets should contain the elements equating to 0. 
// The output list should not contain any duplicate triplets. 
// Duplicate triplet means
// {-1,0,1}, {1,0,-1}, {1,-1,0} all these can be considered as duplicates
// To avoid duplicate triplets, 
// We can first sort the input array before trying to find triplets. 
// This way, we avoid different order duplicate triplets. as, when ever we create the triplet, the lowest element is first added, then the next greater, then the next greater.
// To avoid same order duplicate triplets, we store all our triplets in a hashset, as hashset stores only unique elements. 
// We use a nested loop approach, the outer most loop looks for the first element of the triplet, then the first inner loop will look for the second element of the triplet, then the inner most loop will look for the third element in the triplet. 
// each triplet is then added to our hashset. 
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();

        // Edge case: if the first element of the input array is positive, then return nothing. 


        Arrays.sort(nums);

        // for(int i=0; i<nums.length; i++){
        //     for(int j=i+1; j<nums.length; j++){
        //         for(int k=j+1; k<nums.length; k++){
        //             if(nums[i] + nums[j] + nums[k] == 0){
        //                 result.add(Arrays.asList(nums[i], nums[j], nums[k]));
        //             }
        //         }
        //     }
        // }

        // return new ArrayList<>(result);
        // Time complexity would be:
        // O(n^3)
        // Optimized solution, 
        // For the second and third element of our triplet. We will use a convergent two pointer approach
        // since the array is already sorted
        // This way we reduce the running time complexity to
        // O(n logn) + O(n^2)
        for(int i=0; i<nums.length; i++){
            int left = i + 1;
            int right = nums.length - 1;
            while(left < right){
                int sum = nums[i] + nums[left] + nums[right];
                if(sum == 0){
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                } else if(sum < 0){
                    left++;
                } else {
                    right--;
                }
            }
        }
        return new ArrayList<>(result);

    }
}
