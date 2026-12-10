class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length; 
        if(n==0){
            return 0;
        }
        int longest = 1;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(int key:map.keySet()){
             if(!map.containsKey(key-1)){
                int count =1;
                int x = key;
             while(map.containsKey(x+1)){
                x=x+1;
                count++;
             }
             longest = Math.max(longest,count);

        }
        }

        return longest;
    }
}