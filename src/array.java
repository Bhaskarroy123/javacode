class Arrayexample{
    void demoarray(){
//        int []age = new int[3];
//        int[][]roll = new int[3][2];
//        age[0] = 23;
//        age[1]=34;
//        age[2]= 24;
        int[][]roll = {{3,5},{6,7},{8,9}} ;
        for(int i = 0;i<=roll.length;i++){
            for(int j = 0;j<=2;j++){
                System.out.println(i);
                System.out.println(j);

            }


        }
//        System.out.println(roll[0][0]);
//        System.out.println(roll[1][1]);
//        System.out.println(roll[2][1]);

    }




}
public class array {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.demoarray();
    }
}
