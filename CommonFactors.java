public class CommonFactors {
    public static void main(String[] args) {
        int num1=15;
        int num2=21;
        for(int i=1;i<=Math.min(num1,num2);i++){
            if(num1%i==0 && num2%i==0){
                System.out.println(i);
            }
        }
    }
}