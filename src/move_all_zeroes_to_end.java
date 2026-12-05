import java.util.Scanner;
public class move_all_zeroes_to_end {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("Enter the array size:");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Array elements before sorting:");
        for(int i=0;i< arr.length;i++){
            System.out.println(arr[i]);
        }
        int pos=0;
        for(int i=0;i<n;i++){
            if(arr[i]!=0) {
                int temp = arr[i];
                arr[i] = arr[pos];
                arr[pos] = temp;
                pos++;
            }
        }
        System.out.println("Array elements after sorting:");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        sc.close();
    }
}
