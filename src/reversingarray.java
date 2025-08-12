import java.util.Scanner;
public class reversingarray {
    static void reversearray(int arr[]) {
        int n = arr.length;
        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;

            }
        System.out.println("reversedarray");
        for (int m = 0;m<=arr.length;m++) {
            int x = arr[m];
            System.out.println(x + " ");




        }
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        reversearray(arr);


    }

    }







