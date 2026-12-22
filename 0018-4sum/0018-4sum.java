class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Set<List<Integer>> st = new HashSet<>();
        int n = nums.length;
        for(int i = 0 ; i<n;i++){
            for(int j = i+1; j<n;j++){
                Set<Long> hashset = new HashSet<>();
                for(int k = j+1; k<n;k++){
                  long sum  = nums[i]+nums[j];
                  sum+=nums[k];
                  long fourth = target-(sum);
                  if(hashset.contains(fourth)){
                    List<Integer> temp = new ArrayList<>(
                            Arrays.asList(nums[i], nums[j], nums[k],
                                          (int) fourth)
                        );
                    Collections.sort(temp);
                    st.add(temp);
                  }
                  hashset.add((long)nums[k]);
                }
            }
           
        }
         List<List<Integer>> ans = new ArrayList<>(st);
            return ans;
    }
}