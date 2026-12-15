class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int right = 0;
        int left = 1;
        int result = 0;
        for(int i=0; i<piles.length; i++){
            right = Math.max(right,piles[i]);
        }
        while(left<right){
            int mid = left + (right-left)/2; // 1,4 - 2
            int time = calculateTime(piles,mid); // 6
            // if(time == h) return mid;
            if(time <= h){
                right = mid; // 1 1
            } else{
                left = mid+1;
            }
        }
        return left;
    }
    public int calculateTime(int[] piles, int speed){
        int time = 0;
        for(int i=0; i<piles.length; i++){
            time+=1+(piles[i]-1)/speed;
        }
        return time;
    }
}
