class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left =1;
        int right =0;
        for(int i=0;i<piles.length;i++){
            if(piles[i]>right){
                right =piles[i];
            }
        }
        while(left<right){
            int mid =left+(right-left)/2;
            int hourse =0;
            for(int i=0;i<piles.length;i++){
                hourse =hourse+(piles[i]+mid-1)/mid;
            }
            if(hourse<=h){
                right =mid;
            }
            else{
                left =mid+1;
            }
        }
        return left;
    }
}