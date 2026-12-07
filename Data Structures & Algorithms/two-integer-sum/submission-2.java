class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> number = new HashMap<>();
        number.put(nums[0],0);
        for(int i=1; i<nums.length;i++){
            if(number.containsKey(target-nums[i])) return new int[]{number.get(target-nums[i]),i};
            number.put(nums[i],i);
        }
        return new int[]{0,0};
    }
}
