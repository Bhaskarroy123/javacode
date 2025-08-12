import java.util.Scanner;
public class ArraySearch1 {
    static int searcharray(int arr[],int x){
        int count=0;
        System.out.println("Enter the value of x");

        for(int i = 0;i<arr.length;i++){
            if(arr[i]>x){
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("renter the value of size of array");
        int n =sc.nextInt();
        System.out.println("enter the value of x");
        int x = sc.nextInt();
        int []arr = new int[n];
        System.out.println("Enter the value of of array");
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();

        }
        for(int i = 0;i<arr.length;i++){
            System.out.println(arr[i]+" ");

        }
        int count = searcharray(arr,x);
        System.out.println("count ="+count);



    }
}
