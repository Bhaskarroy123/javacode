public class reversearray2 {
    static int[] reversearray(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];

        int j = arr.length - 1;
        for (int i = 0; i < arr.length; i++) {
            ans[j] = arr[i];
            j--;
        }
        return ans;
    }


    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6};
        int reversed []= reversearray(arr);
        System.out.println("reversedarray");
        for (int x : reversed) {
            System.out.println(x + " ");


        }
    }
}


