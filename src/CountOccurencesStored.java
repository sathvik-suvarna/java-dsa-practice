public class CountOccurencesStored {
    private static int findFirst(int[] arr,int target){
        int low=0;
        int high=arr.length-1;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                ans=mid;
                high=mid-1;
            }else if(arr[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;
    }

    private static int findLast(int[] arr,int target){
        int low=0;
        int high=arr.length-1;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                ans=mid;
                low=mid+1;
            }else if(arr[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;
    }

    public static int findOccurences(int[] arr,int target){
        if(arr==null || arr.length==0){
            return 0;
        }
        int first=findFirst(arr,target);
        if(first==-1){
            return 0;
        }
        int last=findLast(arr,target);
        return last-first+1;
    }

    public static void main(String[] args){
        int[] arr={1,2,2,2,2,3,5};
        System.out.println(findOccurences(arr,2));
        System.out.println(findOccurences(arr,4));
    }
}
