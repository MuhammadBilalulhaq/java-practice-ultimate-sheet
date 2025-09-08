import java.util.Scanner;
public class PopulationAverage {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter how many populations do you want to enter :");
        int count=scanner.nextInt();
        long sum=0;
        for(int i=0;i<count;i++){
            System.out.println("Enter the population "+ (i+1) + ":");
            long population=scanner.nextLong();
            sum+=population;
        }
        double average=(double)sum/count;
        System.out.println("Average population is: " + average);
        scanner.close();
    }
}