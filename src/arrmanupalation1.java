import java.util.Scanner;
public class arrmanupalation1 {
    static int arrmanuplation1(int arr[]){
        int ans = -1;
        int n = arr.length;
        for(int i = 0;i<arr.length;i++){
            for(int j = i+1;j<arr.length;j++){
                if (arr[i]==arr[j]){
//                    arr[i] = -1;
//                    arr[j] = -1;

                }
//                else{
//                    ans++;
//                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of array");
        int n = sc.nextInt();
        int[]arr = new int[n];
        System.out.println("Enter the array");
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("ans = "+arrmanuplation1(arr));

    }


}
