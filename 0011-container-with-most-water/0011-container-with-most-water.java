class Solution {
    public int maxArea(int[] height) {
        int ans=0; int right=height.length-1; int left=0;
        while(left<=right){
            int dist=right-left;
            int minbar=Math.min(height[left],height[right]);
            ans=Math.max(ans,dist*minbar);
            if(height[left]<=height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return ans;
    }
}