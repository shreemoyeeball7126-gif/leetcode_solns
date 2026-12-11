class Solution {
    public int removeDuplicates(int[] nums) {
        int count=0;
        int[] arr=new int[nums.length];
        arr[0]=nums[0];
        if(nums.length>1){
            arr[1]=nums[1];
        }
        
        int ind=2;
        for(int i=2;i<nums.length;i++){
            if(nums[i]==nums[i-2]){
                count++;
            }
            else{
                arr[ind]=nums[i];
                ind++;
            }

        }
        for(int i=0;i<arr.length-count;i++){
            nums[i]=arr[i];
        }
        return arr.length-count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna