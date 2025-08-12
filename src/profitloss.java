import java.util.Scanner;
public class profitloss {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter cp");
        int a = sc.nextInt();
//        System.out.println("Enter sp");
//        int sp = sc.nextInt();
        if(a>99 && a<1000){
            System.out.println("it is three digit no :");
        }
        else{
            System.out.println("not a three digit no");
        }

    }
}
