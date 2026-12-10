public class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int speed = 1;
        int maxSpeed = Arrays.stream(piles).max().getAsInt();
        int res = maxSpeed;

        while(speed <= maxSpeed){

            int k = (speed + maxSpeed)/2;
            int totalTime = 0;
            for (int p : piles) {
                totalTime += Math.ceil((double) p / k);
            }

            if(totalTime <= h){
                res = k;
                maxSpeed = k-1;
            }else{
                speed = k+1;
            }

        }

        return res ;
        
    }
}