public class FibonacciSeries {
    public static void main(String[] args) {
        int N=12;
        int a=0 ,b=1;
        int next;
        for(int i=1;i<=N;i++){
             System.out.print(a+" ,");
             next=a+b;
             a=b;
             b=next;
        }
    }
}