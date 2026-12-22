package patterns.BinarySearch.onAnswer;

public class ShipWithInDays {
    public long shipWithinDays(int[] weights, int days) {
        if (days <= 0 || weights == null || weights.length == 0) { return -1;}
        long low = findMaxWeight(weights);
        long high = findSumOfWeights(weights);
        long mid,candidate=-1L;
        while (low <= high){
            mid = low + (high - low)/2;
            if(canShip(mid,weights,days)){
                candidate = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return candidate;
    }

    private boolean canShip(long mid, int[] weights, int days) {
        int currentDays = 1;
        long currentWeight =0L;
        for(int weight : weights){
            if(weight >mid){
                return false;
            }
            currentWeight += weight;
            if(currentWeight > mid){
                currentWeight = weight;
                currentDays++;
            }
            if(currentDays > days){
                return false;
            }
        }
        return true;
    }

    private int findMaxWeight(int[] weights) {
        int max = Integer.MIN_VALUE;
        for (int weight : weights) {
            max = Math.max(max, weight);
        }
        return max;
    }
    private int findSumOfWeights(int[] weights) {
        int sum = 0;
        for (int weight : weights) {
            sum += weight;
        }
        return sum;
    }
    static void main() {
        System.out.println(new ShipWithInDays().shipWithinDays(new int[]{1,2,3,4,5,6,7,8,9,10}, 5));
        System.out.println(new ShipWithInDays().shipWithinDays(new int[]{3,2,2,4,1,4}, 3));
        System.out.println(new ShipWithInDays().shipWithinDays(new int[]{1,2,3,1,1}, 4));
        System.out.println(new ShipWithInDays().shipWithinDays(new int[]{}, 6));
        System.out.println(new ShipWithInDays().shipWithinDays(new int[]{1, 2, 3}, 0));
        System.out.println(new ShipWithInDays().shipWithinDays(new int[]{312884470}, 312884469));
        System.out.println(new ShipWithInDays().shipWithinDays(new int[]{312884470}, 1));
        /*
        15
        6
        3
        -1
        -1
        312884470
        312884470
         */
    }
}