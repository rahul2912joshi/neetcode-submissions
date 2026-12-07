class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] left = new int[nums.length];
        int[] right = new int[nums.length];
        int[] result = new int[nums.length];
        if(nums.length==0){
            return new int[]{1};
        }
        left[0]=1;
        for(int i=1; i<nums.length; i++){
            left[i] = left[i-1]*nums[i-1];
        }
        right[nums.length-1]=1;
        for(int i=nums.length-2; i>=0; i--){
            right[i] = right[i+1]*nums[i+1];
        }
        for(int i=0; i<nums.length; i++){
            result[i] = left[i]*right[i];
        }
        return result;
    }
}

// 1 2 4 6 1
// 1 1 2 8
// 48 24  6 1