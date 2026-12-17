class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int total = 0;

        for(int n : nums){
            if(n == 1){
                count++;
                total = Math.max(count,total);
            }
            else{
                count=0;
            }
        }
         return total;
    }
   
    
}
