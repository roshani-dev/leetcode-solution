public class MaxSubarray {
    //kadane's algorithm
    public static void main(String[] args){
        int arr[] = {2,4,6,8,10};
        int currentSum = 0;
        int maxsum = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            currentSum += arr[i];
            if(currentSum > maxsum){
                maxsum = currentSum;
            }
            if(currentSum < 0){
                currentSum = 0;
            }
        }
        System.out.println("Maximum Subarray Sum: " + maxsum);

    }
}
