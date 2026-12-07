class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> count = new HashMap<>();
        for(int num:nums){
            count.put(num,count.getOrDefault(num,0)+1);
        }
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) -> b[1]-a[1]);
        for(Map.Entry<Integer,Integer> entry: count.entrySet()){
            maxHeap.offer(new int[]{entry.getKey(),entry.getValue()});
        }
        int[] result = new int[k];
        for(int i=0; i<k; i++){
            result[i] = maxHeap.poll()[0];
        }
        return result;
    }
}
