import java.util.Scanner;
class Return {
    void Search() {
        Scanner Sc = new Scanner(System.in);
        System.out.println("enter the length of array");
        int n = Sc.nextInt();
//        System.out.println("enter ans");
        //int ans = Sc.nextInt();
        int[][] arr = new int[n][n];
        System.out.println("Enter Array" + n);
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = Sc.nextInt();

            }
        }
            for (int i = 0; i < arr.length; i++) {
                for(int j = 0;j<n;j++) {

                    System.out.println(arr[i][j]+"  \t");
                }
                System.out.println();
            }
        //System.out.println();
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }
//        boolean found = false;
//        for (int i = 0; i < arr.length; i++) {
//            if (ans == arr[i]) {
//                System.out.println("found");
//                System.out.println(1);
//                found = true;
//                break;
//            }
//        }
////    if (found == true){
////        System.out.println("found");
////        System.out.println(1);
////    }
//       if(!found){
//           System.out.println("not  found");
//           System.out.println(-1);
    }


        }


    public class returnIndices {
        public static void main(String[] args) {
            Return obj = new Return();
            obj.Search();
        }
    }

