import java.util.Scanner;
class Array2{
    void Array2sum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value row");
        int i = sc.nextInt();
        System.out.println("Enter the value column");
        int j = sc.nextInt();
        int ans = 0 ;
        int [][]arr = new int[i][j];
        System.out.println("Enter array");
        for(int n = 0;n<i;n++){
            for(int m = 0;m< j;m++){
                arr[n][m] = sc.nextInt();
            }
        }
        System.out.println("Array :");
        for(int n = 0;n< i;n++){
            for(int m = 0;m< j;m++){
                System.out.println(arr[n][m]+" ");

    }
}
        for(int n = 0;n< i;n++) {
            for (int m = 0; m < j; m++) {
                ans += arr[n][m];
            }
        }
        System.out.println(ans);


        }
        }
public class Arraysum2 {
    public static void main(String[] args) {
        Array2 a2 = new Array2();
        a2.Array2sum();
    }
}