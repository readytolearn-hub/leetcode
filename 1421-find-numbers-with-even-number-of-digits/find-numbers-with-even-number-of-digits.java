class Solution {
    public int findNumbers(int[] nums) {
        
        int sum=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
             int digit=nums[i];
            while(digit!=0){
                digit=digit/10;
                sum+=1;

            }
            if(sum%2==0){
                count+=1;
            }
              sum=0;
        }
      return count;
        
    }
}