class Solution {
    public long interchangeableRectangles(int[][] rectangles) {
        Map<Double,Integer> c=new HashMap<>();
        long r=0;
        for(int[] re:rectangles){
            double ra=(double)re[0]/re[1];
            r+=c.getOrDefault(ra,0);
            c.put(ra,c.getOrDefault(ra,0)+1);

        }
        return r;
    }
}
