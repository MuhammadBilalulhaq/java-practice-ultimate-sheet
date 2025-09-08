import java.util.Scanner;
public class LowercaseAlphabet {
    public static void main(String[] args) {
       Scanner scanner =new Scanner(System.in);
       System.out.println("Enter an alphabet:");
       String input=scanner.nextLine();
       if(input.length()==1 && Character.isLetter(input.charAt(0))){
           char lowerChar=Character.toLowerCase(input.charAt(0));
           System.out.println(lowerChar);
       }else{
           System.out.println("Enter a single alphabet");
       }
       scanner.close();
    }
}