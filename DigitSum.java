public class DigitSum {
    public static void main(String[] args) {
        String numstr="2581";
        int num=Integer.parseInt(numstr);
        int sum=0;
        while (num>0) {
            int digit=num%10;
            sum+=digit;
            num=num/10;
        }
        System.out.println(sum);
    }
}