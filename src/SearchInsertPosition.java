public class SearchInsertPosition {
    public static int searchInsert(int[] nums, int target) {
        int low=0;
        int high=nums.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return low;
    }
    public static void main(String[] args){
        int[] nums={-1,0,3,5,9,12};
        int target=4;
        System.out.println(searchInsert(nums,target));
    }
}