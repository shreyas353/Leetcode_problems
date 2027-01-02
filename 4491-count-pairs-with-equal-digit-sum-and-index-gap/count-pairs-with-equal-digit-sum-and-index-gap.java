class Solution {
    public long countPairs(int[] nums, int d) {
        long count=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=d;i<nums.length;i++){
            int sum=digitSum(nums[i-d]);
            map.put(sum,map.getOrDefault(sum,0)+1);
            int curr=digitSum(nums[i]);
            count=count+map.getOrDefault(curr,0);
        }
        return count;
    }
    public int digitSum(int n){
        int sum=0;
        while(n!=0){
            int digit=n%10;
            sum=sum+digit;
            n=n/10;
        }
        return sum;
    }
}