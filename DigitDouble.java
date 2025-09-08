import java.util.Scanner;
public class DigitDouble {
    public static void main(String[] args) {
       Scanner scanner=new Scanner(System.in);
       System.out.println("Enter a number between 0-9:");
       String num=scanner.nextLine();
       char ch=num.charAt(0); 
       int digit=ch-'0';
       int result=digit*2;
       System.out.println(result);
       scanner.close();
    }
}