class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod=1;
        int count= 0;
        int[] answer = new int[nums.length];
        for(int n: nums){
            if(n==0){
                count++;
            }
            else{
                prod=prod*n; 
            }  
        }
        if(count>1){
            return answer;
        }
        if(count == 1){
            for(int i = 0; i < nums.length; i++){
                if(nums[i] == 0){
                    answer[i] = prod;
                }
            }
            return answer;
        } 
        for(int i = 0; i < nums.length; i++){
            answer[i] = prod / nums[i];
        } 
        return answer;
    }
}