import java.util.Scanner;
class Abc {
    //    Algebra() {
//        System.out.println("construct sum class");
//    }
    int add(int a, int b) {
        int ans = a + b;
        return ans;
    }
}

public class Algebra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("the value a");
        int a = sc.nextInt();
        System.out.println("the value b");
        int b = sc.nextInt();

        Abc obj = new Abc();
        int ans = obj.add(a, b);
        System.out.println(ans);

    }
}