import java.util.Scanner;
class MYArray{
//    void multiple(){
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the length of  array");
//        int n = sc.nextInt();
//        int[] arr = new int[n];
//        int multiple = 1;
//        System.out.println("Enter the array"+n);
//        for (int i = 0; i < n; i++) {
//            arr[i] = sc.nextInt();
//        }
//        for (int i =0;i<n;i++){
//            System.out.println(arr[i]);
//        }
//
//        System.out.println("value of multiple");
//
//        for(int i =0; i<n;i++){
//            multiple = multiple * arr[i];
//        }
//        System.out.println(multiple);
//
//    }
//}

    void sum() {
        Scanner sc = new Scanner(System.in);
       System.out.println("Enter the length of  array");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum = 0;
        System.out.println("Enter the array"+n);
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i =0;i<n;i++){
            System.out.println(arr[i]);
        }

        System.out.println("value of sum");

        for(int i =0; i<n;i++){
            sum = sum +arr[i];
        }
        System.out.println(sum);

    }
}
public class sumArray {
    public static void main(String[] args) {
        MYArray obj = new MYArray();
//        obj.multiple();
//
        obj.sum();



    }
    }



