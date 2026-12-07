import java.util.Scanner;
import java.util.HashSet;
public class DistinctElementsHashset {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int n=sc.nextInt();
        if(n<0){
            System.out.println("Invalid array size:");
            sc.close();
            return;
        }
        int[] arr=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt();
        }
        HashSet<Integer> set=new HashSet<>();
        for(int x:arr){
           set.add(x);
        }
        System.out.println("The distinct elements are:"+set+" ");
        System.out.println("The total distinct elements in array are:"+set.size());
        sc.close();
    }
}
