import java.util.Scanner;
public class fact {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of num");
        int num = sc.nextInt();
        int factorial = 1;
        for(int i =1;i<= num ; i++){
            factorial = factorial *i;
            //System.out.println(factorial);
        }
        System.out.println(factorial);


    }
}
