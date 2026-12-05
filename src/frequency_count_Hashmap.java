import java.util.HashMap;
import java.util.Scanner;
public class frequency_count_Hashmap {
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
        for(int x:arr){
            if (freq.containsKey(x)) {
                freq.put(x, freq.get(x) + 1);
            } else {
                freq.put(x, 1);
            }
        }
        for (int key : freq.keySet()) {
            int count = freq.get(key);
            System.out.println(key + " occurs " + count + (count == 1 ? " time" : " times"));
        }
        sc.close();
    }
}
