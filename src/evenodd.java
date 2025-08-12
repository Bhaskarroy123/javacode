import java.util.Scanner;
//class condition{
//    void check(){
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the value of num");
//        int num = sc.nextInt();
//        if(num%2 == 0){
//            System.out.println("the number is even");
//        }
//
//        else{
//            System.out.println("The number is odd");
//        }
//    }
//}
public class evenodd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of num");
        int num = sc.nextInt();
        condition obj = new condition();
        int result = obj.check(num);
        System.out.println(result);
//
        }
    }
class condition {
    int check(int num) {
        if (num % 2 == 0) {
            System.out.println("the number is even");
        } else {
            System.out.println("The number is odd");
        }
        return (num);
    }
}
