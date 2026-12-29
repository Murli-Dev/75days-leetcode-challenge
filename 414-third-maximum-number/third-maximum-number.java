class Solution {
    public int thirdMax(int[] nums) {
        int firstMax =nums[0];
        int secondMax =0;
        int thirdMax  =0;

        
        boolean second =false;
        boolean third =false;

        for(int i=1;i<nums.length;i++){
            if( nums[i]==firstMax||
               second && nums[i]==secondMax ||
               third && nums[i]==thirdMax ){
                continue;
               }

               if(nums[i]>firstMax){
                 thirdMax =secondMax;
                 third =second;
                 secondMax =firstMax;
                 second =true;
                 firstMax =nums[i];
               }
               else if(!second || nums[i]>secondMax){
                thirdMax =secondMax;
                third =second;
                secondMax =nums[i];
                second =true;
               }
               else if(!third || nums[i]>thirdMax){
                thirdMax =nums[i];
                third =true;
               }
        }
               if(third){
                return thirdMax;
               }
               return firstMax;
        
    }
}