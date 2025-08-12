import java.util.Scanner;
public class multiple {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter number");
        int n = sc.nextInt();
        for(int i = 1;i<=10;i++){
             int multiple = n*i;
            System.out.println(multiple);
        }

    }
}
