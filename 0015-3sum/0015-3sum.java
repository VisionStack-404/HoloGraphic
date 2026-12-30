class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        int sum =0;
        Set<List<Integer>> m = new HashSet<>();
        Arrays.sort(nums);
        for(int i = 0 ;i <n-2;i++){
            
            int l =i+1,r=n-1;
            while(l < r){
                sum = nums[i]+nums[l]+nums[r];
                if( sum <0){
                    l++;
                }
                else if(sum > 0){
                    r--;
                }
                else{
                    m.add(Arrays.asList(nums[i],nums[l],nums[r]));
                   
                  l++;
                  r--;
                }
            }
        }
        
       
        return new ArrayList<>(m);
    }
}