class Solution {
    public int subarraySum(int[] nums, int k) {
       HashMap<Long,Integer> map = new HashMap<>();
       map.put(0L,1);
       long sum = 0;
       int count = 0;
      
       for(int i = 0; i<nums.length;i++ ){
        sum+=nums[i];
       long rem = sum-k;
       if(map.containsKey(rem)){
        count += map.get(rem);// this adds the frequency of the rem in the count
       }
       map.put(sum,map.getOrDefault(sum,0)+1);
       }
       return count;
    }
}