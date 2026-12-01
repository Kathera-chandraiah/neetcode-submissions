class Solution {
    public int[] twoSum(int[] nums, int target) {

      
    //   for(int i=0;i<nums.length;i++){
    //     for(int j=i+1;j<nums.length;j++){
    //         if(nums[i]+nums[j]==target)
    //             return new int[]{i,j};
    //     }
    //   }




     Map<Integer,Integer> map = new HashMap<>();

     for(int i=0;i<nums.length;i++){

        int value = target - nums[i];

        if(!map.containsKey(value))
            map.put(nums[i],i);
        else{
            return new int[]{map.get(value),i};
        }
     }

       return new int[]{};
    }
}
