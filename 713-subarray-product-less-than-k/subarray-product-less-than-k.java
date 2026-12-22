class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k<=1){
            return 0;
        }
        int low=0;
        int high=0;
        int product=1;
        int count=0;
        for(high=0;high<nums.length;high++){
            product=product*nums[high];
            while(product>=k){
                product=product/nums[low];
                low++;
            }
            count=count+high-low+1;
        }
        return count;
    }
}