import java.util.Scanner;
class Mysearch{
    void input(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array length");
        int n = sc.nextInt();
        int arr[] = new int[n];
        int ans = 0;
        System.out.println("enter value"+n);

        for (int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("you enter");
        for (int i =0;i<n;i++){
            System.out.println(arr[i]);
        }
        System.out.println("Max value");
        for(int i = 0;i<n;i++){
            if(ans<arr[i]){
                ans = arr[i];
            }

        }
        System.out.println(ans);
    }
}

public class inputArray {
    public static void main(String[] args) {
        Mysearch obj = new Mysearch();
        obj.input();


    }
}
