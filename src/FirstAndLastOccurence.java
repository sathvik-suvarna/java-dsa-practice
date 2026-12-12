import java.util.Arrays;
public class FirstAndLastOccurence {
    public static int[] findOccurences(int[] arr,int target){
        int first=-1;
        int last=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                if(first==-1){
                    first=i;
                }
                last=i;
            }
        }
        return new int[]{first,last};
    }

    public static void main(String[] args){
        int[] arr={20,30,20,10,60,20};
        int target=20;
        System.out.println(Arrays.toString(findOccurences(arr,target)));
    }
}
