import java.util.Scanner;
import java.util.HashMap;
public class NonRepeatingElement {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("Size must be positive!!");
            sc.close();
            return;
        }
        int[] arr=new int[n];
        System.out.println("Enetr array elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        HashMap<Integer,Integer> freq=new HashMap<>();
        for (int x : arr) {
            freq.put(x, freq.getOrDefault(x, 0) + 1);
        }
        boolean found = false;
        for (int x : arr) {
            if (freq.getOrDefault(x,0) == 1) {
                System.out.println("The first non repeating element is: "+x);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No non-repeating element");
        }
        sc.close();
    }
}
