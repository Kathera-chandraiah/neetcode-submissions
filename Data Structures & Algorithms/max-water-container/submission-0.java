class Solution {
    public int maxArea(int[] heights) {

        int i=0,j = heights.length-1, maxSum = Integer.MIN_VALUE , leftMax =heights[0],rightMax = heights[heights.length-1];

        while(i<j){
            int min = leftMax;
            if(min>rightMax)
                min = rightMax;
            int sum = 0;
            if(heights[i]<heights[j]){

                sum = sum + (min * (j-i));
                i++;
                if(heights[i]>leftMax)
                    leftMax = heights[i];
            }else{
                sum = sum + (min * (j-i));
                j--;
                
                if(heights[j]>rightMax)
                    rightMax = heights[j];
            }

            if(sum > maxSum)
                maxSum = sum;
        }
        return maxSum;
    }
}
