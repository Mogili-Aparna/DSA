package patterns.BinarySearch.onAnswer;
public class kokoEatingBananaLC875 {
    public int minEatingSpeed(int[] piles, int h) {
        if(h <= 0 || piles.length ==0) return -1;
        if(h<piles.length) return -1;//or throw illegalArgumentException;
        int low = 1;
        int high = getMax(piles);
        int mid,k=-1;
        while(low<=high){
            mid = low + (high-low)/2;
            if(canFinishWithinHours(mid,piles,h)){
                k=mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return k;
    }
    public boolean canFinishWithinHours(int k,int[] piles,int h){
        long hours = 0;
        for(int pile:piles){
            hours+=((pile -1)/k)+1;
            if(hours>h)
                return false;
        }
        return true;
    }
    public int getMax(int[] piles){
        int max = Integer.MIN_VALUE;
        for(int i=0;i<piles.length;i++){
            if(piles[i]<1) {
                throw new IllegalArgumentException("every pile should have at least one banana");
            }
            max = Math.max(max,piles[i]);
        }
        return max;
    }

    static void main() {
        System.out.println(new kokoEatingBananaLC875().minEatingSpeed(new int[]{3,6,7,11},8));
        System.out.println(new kokoEatingBananaLC875().minEatingSpeed(new int[]{30,11,23,4,20},5));
        System.out.println(new kokoEatingBananaLC875().minEatingSpeed(new int[]{30,11,23,4,20},6));
        System.out.println(new kokoEatingBananaLC875().minEatingSpeed(new int[]{},6));
        System.out.println(new kokoEatingBananaLC875().minEatingSpeed(new int[]{1,2,3},0));
        System.out.println(new kokoEatingBananaLC875().minEatingSpeed(new int[]{312884470},312884469));
        System.out.println(new kokoEatingBananaLC875().minEatingSpeed(new int[]{312884470},1));
        /*
        * o/p in console :
        *
          4
          30
          23
          -1
          -1
           2
           312884470
        * */
    }
}
