import java.util.Scanner;
public class two_sum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr the array size:");
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("Array size must be positive!!");
            sc.close();
            return;
        }
        int[] arr=new int[n];
        System.out.println("Enter the array elements:");
        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the target value:");
        int target=sc.nextInt();
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                int sum=arr[j]+arr[i];
                if(sum==target) {
                    System.out.println("The two indices of traget are: " + i + " and " + j);
                    sc.close();
                    return;
                }
            }
        }
        System.out.println("There is no indices that match the target value!!");
        sc.close();
    }
}
