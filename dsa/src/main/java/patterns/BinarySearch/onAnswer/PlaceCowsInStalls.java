package patterns.BinarySearch.onAnswer;

import java.util.Arrays;

public class PlaceCowsInStalls {
    /*
    * The problem asks us to maximise the minimum distance between cows.
    * With only one cow, there is no pair of cows, so the minimum distance is undefined.
    * Usually, the problem constraints require at least two cows.
    * I'm returning -1 when cows < 2
    * */
    public long placeCowsInStalls(int[] stalls,int cows) {
        if(stalls == null || stalls.length == 0 || cows <2) { return -1;}
        if(stalls.length<cows) { return -1;}
        long low = 1L;
        long high = findMaxDistance(stalls);
        long mid,candidate=-1L;
        Arrays.sort(stalls);
        while (low <= high) {
            mid = low+(high-low)/2;
            if(canPlaceCowsInStalls(mid,stalls,cows)){
                candidate = mid;
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return candidate;
    }

    private boolean canPlaceCowsInStalls(long mid, int[] stalls, int cows) {
        int cowsPlaced = 1;
        long nextRequiredPosition = stalls[0]+mid;
        for(int i=1;i<stalls.length;i++){
            if(stalls[i]>=nextRequiredPosition){
                cowsPlaced++;
                nextRequiredPosition = stalls[i]+mid;
            }
            if(cowsPlaced==cows){
                return true;
            }
        }
        return false;
    }

    private int findMaxDistance(int[] stalls) {
        int maxDistance = Integer.MIN_VALUE;
        int minDistance = Integer.MAX_VALUE;
        for(int stall:stalls){
            maxDistance = Math.max(maxDistance,stall);
            minDistance = Math.min(minDistance,stall);
        }
        return maxDistance-minDistance;
    }
    static void main() {
        System.out.println(new PlaceCowsInStalls().placeCowsInStalls(new int[]{1,4,8,10}, 5));
        System.out.println(new PlaceCowsInStalls().placeCowsInStalls(new int[]{3,2,8,4,1,10}, 3));
        System.out.println(new PlaceCowsInStalls().placeCowsInStalls(new int[]{1,10,3,7,5}, 2));
        System.out.println(new PlaceCowsInStalls().placeCowsInStalls(new int[]{}, 6));
        System.out.println(new PlaceCowsInStalls().placeCowsInStalls(new int[]{1, 2, 3}, 0));
        System.out.println(new PlaceCowsInStalls().placeCowsInStalls(new int[]{312884470}, 312884469));
        System.out.println(new PlaceCowsInStalls().placeCowsInStalls(new int[]{312884470}, 1));
        /*
            -1
            3
            9
            -1
            -1
            -1
            -1
         */
    }
}
/*

1) arr = 1 2 3 4 8 10 ,cows=3
low = 1
high = 9
 mid = 1 + 9 /2 =5
    1 ,8 13  X
 high = 4
 mid 2
    1,3,8  \/
 low = 3
 mid 3
    1,4,8  \/
 low =4
 mid 4
    1,8,12  X
 high = 3
 low>high break

 ==========================
 2) 1,3,5,7,10 c=2
 low =1
 high =9
 mid = 5
    1 , 7 V
 low = 2
 mid = 5
    1,7 V
 low = 3
 mid = 6
    1,7 V
 low = 4
 mid = 6
    1,7 V
 low = 5
 mid = 7
    1,10 V
 low = 6
 mid = 7
    1,10 V
 low = 7
 mid = 8
    1,10 V
 low = 8
 mid = 8
    1,10 v
 low = 9
 mid = 9
    1,10 v
 low = 10
 low>high X
 max =9

 ====================

 */

