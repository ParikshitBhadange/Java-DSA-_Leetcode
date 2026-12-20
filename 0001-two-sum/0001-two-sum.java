class Solution {
    public int[] twoSum(int[] nums, int target) {

        // Brute Force O(n^2) O(1)
        // for(int i=0; i< nums.length; i++ ){
        //     for(int j = i+1; j< nums.length; j++){
        //         if(nums[i] + nums[j] == target){
        //             return new int[] {i,j};
        //         }
        //     }
        // }
        // return new int[]{};

    // Optimal Approch O(n) O(n)

    Map<Integer, Integer> seen = new HashMap<>();
    for(int i =0; i<nums.length; i++){
        int need = target -nums[i];
        if(seen.containsKey(need)){
            return new int[] {seen.get(need), i};
        }
        seen.put(nums[i], i);
    }
    return new int[]{};


    }
}