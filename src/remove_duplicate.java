import java.util.Scanner;
public class remove_duplicate {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the aray size:");
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("Size must be positive!!");
            sc.close();
            return;
        }
        int[] arr=new int[n];
        System.out.println("Enter the array elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("Array elements are:");
        for(int x:arr){
            System.out.println(x);
        }
        int uniqueIndex=0;
        for(int j=1;j<n;j++){
            if(arr[j]!=arr[uniqueIndex]){
                uniqueIndex++;
                arr[uniqueIndex]=arr[j];
            }
        }
        int newLength=uniqueIndex+1;
        System.out.println("Array after removing duplicates:");
        for(int i=0;i<newLength;i++){
            System.out.println(arr[i]);
        }
        sc.close();
    }
}
