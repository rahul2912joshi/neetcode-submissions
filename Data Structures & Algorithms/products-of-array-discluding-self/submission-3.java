class Solution {
    public int[] productExceptSelf(int[] nums) {
        int left = 1;
        int[] result = new int[nums.length];
        for(int i=0; i<nums.length; i++){
            result[i] = left;
            left = left*nums[i];
        }
        int right = 1;
        for(int i=nums.length-1; i>=0; i--){
            result[i] = right*result[i];
            right = right*nums[i];
        }
        return result;
    }
}

// 1 2 4 6

// 1 1 2 8

//48  24  12 8

// 24