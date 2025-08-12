import java.util.Scanner;
public class targetsum {
    static int targetsum(int arr[], int target) {
        int count = 0;
        int n = arr.length;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    count++;
                }
            }

        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of array length");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the value of target");
        int target = sc.nextInt();
        System.out.println("Enter the value of array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");
        }
        int count = targetsum(arr, target);
        System.out.println("count = " + count);
    }
}

