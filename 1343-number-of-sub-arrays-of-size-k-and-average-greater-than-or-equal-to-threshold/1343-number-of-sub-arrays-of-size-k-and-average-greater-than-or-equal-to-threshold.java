class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int targetsum = k * threshold;
        int currentsum = 0;
        int count = 0;

        for(int i = 0; i < k; i++){
            currentsum += arr[i];
        }

            if(currentsum >= targetsum){
                count++;
            }
        
        for(int i = k; i < arr.length; i++){
            currentsum += arr[i] - arr[i-k];

            if(currentsum >= targetsum){
                count++;
            }
        }
        return count;
    }
}