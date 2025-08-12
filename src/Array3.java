import java.util.Scanner;
public class Array3 {
    static int countArray(int arr[],int x){
        int count = 0;
        for(int i = 0;i<arr.length;i++){
            if(arr[i]==x){
                count++;
            }
        }
        return (count);


        }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array");
        int n = sc.nextInt();
        int[]arr = new int[n];
        System.out.println("Enter the value of x");
        int x = sc.nextInt();
        System.out.println("Enter the value of Array");
        for(int i = 0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i = 0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
        int count = countArray(arr,x);

        System.out.println("count ="+count);


    }

    }

