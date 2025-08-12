import java.util.Scanner;
public class Algebra2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a");
        int a = sc.nextInt();
        System.out.println("Enter the value of b");
        int b = sc.nextInt();
//        System.out.println("sum =");
//        int sum = a+b;
//        System.out.println(sum);
//        System.out.println("subtraction =");
//        int sub = a - b;
//        System.out.println(sub);
//        System.out.println("multiple = ");
//        int multiple = a * b;
//        System.out.println(multiple);
//        System.out.println("Division = ");
//        float div = a/b;
//        System.out.println(div);


        Sum s1 = new Sum();
        int total = s1.sum(a,b);
        System.out.println(total);
        Subtract s2 = new Subtract();
        int sub = s2.Subtract(a,b);
        System.out.println(sub);
        Multiple s3 = new Multiple();
        int multiple = s3.multiple(a,b);
        System.out.println(multiple);
        Division s4 = new Division();
        float div = s4.division(a,b);
        System.out.println(div);
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the value of a");
//        int a = sc.nextInt();
//        System.out.println("Enter the value of b");
//        int b = sc.nextInt();
    }
}
class Sum{
    int sum(int a,int b){
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the value of a");
//        int a = sc.nextInt();
//        System.out.println("Enter the value of b");
//        int b = sc.nextInt();
        System.out.println("sum =");
        int sum =  a +  b;
//        System.out.println(sum);
        return (sum);
    }
}
class Subtract{
    int Subtract(int a,int b){
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the value of a");
//        int a = sc.nextInt();
//        System.out.println("Enter the value of b");
//        int b = sc.nextInt();
        System.out.println("subtraction =");
        int sub = a - b;
//
        return (sub);

    }
}
class Multiple{
    int multiple(int a,int b){
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the value of a");
//        int a = sc.nextInt();
//        System.out.println("Enter the value of b");
//        int b = sc.nextInt();
        System.out.println("multiple = ");
        int multiple = a * b;
//
        return (multiple);

    }
}
class Division{
    int division(int a,int b){
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the value of a");
//        int a = sc.nextInt();
//        System.out.println("Enter the value of b");
//        int b = sc.nextInt();
        System.out.println("Division = ");
        int div = a/b;
//        System.out.println(div);
        return(div);
    }


}

