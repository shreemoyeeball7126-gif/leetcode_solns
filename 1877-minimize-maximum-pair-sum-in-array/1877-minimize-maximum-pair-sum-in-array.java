class Solution {
    public int minPairSum(int[] nums) {
        int[]arr=new int[nums.length/2];
        int ind=0;
        Arrays.sort(nums);
        int left=0;
        int right=nums.length-1;
        while(left<right){
            arr[ind]=nums[left]+nums[right];
            left++;
            right--;
            ind++;
        }
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            max=Math.max(max,arr[i]);
        }
        return max;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna