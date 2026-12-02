public class Solution {
    public static void main(String args[]){
        int arr[]={1,2,3,4,5,6,7};
        int n=arr.length;
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        System.out.println("The largest element in the array is: " + largest);
    }
}
