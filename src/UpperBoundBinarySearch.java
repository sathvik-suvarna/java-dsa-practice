public class UpperBoundBinarySearch {
    public static int search(int[] arr,int target){
        int low=0;
        int high=arr.length-1;
        int ans=arr.length;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]>target){
                high=mid-1;
                ans=mid;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args){
        int[] arr={1,2,2,2,3,5};
        System.out.println(search(arr,2));
        System.out.println(search(arr,4));
        System.out.println(search(arr,0));
    }
}
