import java.util.Scanner;
public class DiscountCalculator {
    public static void main(String[] args) {
       Scanner scanner=new Scanner(System.in);
       System.out.println("Enter the original price:");
       double originalPrice=scanner.nextDouble();
       System.out.println("Enter the discounted percentage:");
       double discountedPercentage=scanner.nextDouble();
       double discountAmount=(discountedPercentage/100)*originalPrice;
       double discountedPrice=originalPrice-discountAmount;
       System.out.print("The discounted price of this product is:"+discountedPrice+"$");
       scanner.close();
    }
}