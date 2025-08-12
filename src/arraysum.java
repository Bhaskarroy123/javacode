import java.util.Scanner;
public class arraysum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        int ans= 0;
        int target = 7;
        for(int i = 0;i < arr.length;i++){
            arr[i] = sc.nextInt();

                }
        for(int i = 0;i < arr.length;i++){
            System.out.println(arr[i]+ " ");

        }
        for(int i = 0;i< arr.length; i++){
            for(int j = i+1;j<arr.length;j++) {
                if (arr[i] + arr[j] == target ) {
                    ans++;
                    System.out.println(ans);

                }
            }

                }

            }

        }




