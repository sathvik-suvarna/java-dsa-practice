import java.util.Arrays;
public class StartingEndingPosition {
    public static int[] searchRange(int[] nums, int target) {
        int first=findBound(nums,target,true);
        if(first==-1){
            return new int[]{-1,-1};
        }
        int last=findBound(nums,target,false);
        return new int[]{first,last};
    }
    private static int findBound(int[] nums,int target,boolean isFirst){
        int low=0;
        int high=nums.length-1;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]<target){
                low=mid+1;
            }else if(nums[mid]>target){
                high=mid-1;
            }else{
                ans=mid;
                if(isFirst){
                    high=mid-1;
                }else{
                    low=mid+1;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args){
        int[] nums={5,7,7,8,8,10};
        System.out.println(Arrays.toString(searchRange(nums,8)));
        System.out.println(Arrays.toString(searchRange(nums,6)));
        System.out.println(Arrays.toString(searchRange(nums,0)));
    }
}
