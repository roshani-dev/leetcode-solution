public class MaxSubarray {
    //prefix sum approach
    public static void main(String[] args){
        int arr[] = {2,4,6,8,10};
        int prefix[] = new int[arr.length];
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        prefix[0] = arr[0];
        for(int i =0;i<prefix.length;i++){
            prefix[i]= prefix[i-1]+arr[i];

        }
        for(int i =0;i<arr.length;i++){
            int start = i;
            for(int j = i;j<arr.length;j++){
                int end = j;
                currSum = start==0?prefix[end]:prefix[end]-prefix[start-1];
                if(currSum>maxSum){
                    maxSum=currSum;
                }
            }
        }
        System.out.println("Maximum Subarray Sum: " + maxSum);

    }
}
