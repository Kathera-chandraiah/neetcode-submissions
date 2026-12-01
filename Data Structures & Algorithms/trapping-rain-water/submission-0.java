class Solution {
    public int trap(int[] height) {

        int i = 0 , j = height.length-1,leftMax = height[0] , rightMax = height[height.length-1];
        int sum =  0;
        while(i<j){
                int min = leftMax;
                if(min>rightMax)
                    min = rightMax;

                if(height[i]<=height[j]){

                    sum =  sum + min - height[i];
                    i++;

                    if(height[i]>leftMax)
                        leftMax = height[i];
                }else{
                    
                    sum = sum + min - height[j];
                    j--;
                    if(height[j]>rightMax)
                        rightMax = height[j];
                }
        }

        return sum;
        
    }
}
