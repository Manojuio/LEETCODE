class Solution {
    public long repairCars(int[] ranks, int cars) {
        long l = 1;
        long r = ranks[0];
        for(int i =1;i<ranks.length;i++){
            r = Math.min(r,ranks[i]);
        }
        long h = r * cars * cars;
        while(l<h){
            long m = l+(h-l)/2;
            if(f(ranks,m)>=cars){
                h = m;
            }
            else{
                l = m+1;
            }
        }
        return l;
    }
    private long f(int[] ranks, long time) {
        long total = 0;
        for (int rank : ranks) {
            total += (long) Math.sqrt(time / rank);
        }
        return total;
    }

}