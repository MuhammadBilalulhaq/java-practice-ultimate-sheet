import java.util.Scanner;
public class ArraySearch2D {
    public static void main(String[] args) {
      Scanner scanner=new Scanner(System.in);
      System.out.println("Enter the number of rows in array");
      int rows=scanner.nextInt();
      System.out.println("Enter the number of columns in array ");
      int columns=scanner.nextInt();
      int [][]number=new int[rows][columns];
      for(int i=0;i<rows;i++){
        for(int j=0;j<columns;j++){
            number[i][j]=scanner.nextInt();
        }
      }
      System.out.println("Enter the number to search: ");
      int x=scanner.nextInt();
      boolean found=false;
      for(int i=0;i<rows;i++){
        for(int j=0;j<columns;j++){
            if(number[i][j]==x){
                System.out.println("Found at: "+i+" "+j);
                found=true;
            }
        }
      }  
      if(!found){
        System.out.println("Not found");
      }
      scanner.close();
    }
}