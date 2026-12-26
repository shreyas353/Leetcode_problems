class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
        int[] arr=new int[101];
        for(int i=0;i<bulbs.size();i++){
            int nums=bulbs.get(i);
            arr[nums]=1-arr[nums];
        }
        for(int i=0;i<=100;i++){
            if(arr[i]==1){
                ans.add(i);
            }
        }
        return ans;
    }
}