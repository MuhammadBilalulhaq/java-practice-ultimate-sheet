public class ArraySum {
    public static void main(String[] args) {
       int[] X = {90, 45, 12, 5, -1, 747, 2, 77};
       int sum=0;
       for(int i=0;i<X.length;i++){
        sum+=X[i];
       }
       System.out.println(sum);
    }
}