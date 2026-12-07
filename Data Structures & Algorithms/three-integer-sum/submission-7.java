class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if(nums.length==0) return result;
        Arrays.sort(nums);
        for(int i=0; i<nums.length && nums[i]<=0; i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            int left=i+1,right=nums.length-1;
            
            while(left<right){
                int sum = nums[left]+nums[right];
                if(sum+nums[i]==0){
                List<Integer> triplet = new ArrayList<>(Arrays.asList(nums[i],nums[left],nums[right]));
                result.add(triplet);
                left++;right--;
                while(left<nums.length && nums[left]==nums[left-1]) {left++;}
                while(right>=0 && nums[right]==nums[right+1]) {right--;}
            }
            else if(sum+nums[i]>0) right--;
            else left++;
            }
            
        }
        return result;
    }
}

// -4 -1 -1 0 1 2