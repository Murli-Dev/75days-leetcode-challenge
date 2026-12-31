class Solution {
    public int minSpeedOnTime(int[] dist, double hour) {
        if(hour<=dist.length-1){
            return -1;
        }
        int left =1;
        int right =10000000;
        int ans =-1;
        while(left<=right){
            int mid =left +(right-left)/2;
            double time =0;
            for(int i=0;i<dist.length;i++){
                if(i==dist.length-1){
                    time+= (double)dist[i]/mid;
                }
                else{
                    time+= (dist[i]+mid-1)/mid;
                }
            }
            if(time<=hour){
                right =mid-1;
                ans =mid;
            }
            else{
                left =mid+1;
            }
        }
        return ans;
    }
}