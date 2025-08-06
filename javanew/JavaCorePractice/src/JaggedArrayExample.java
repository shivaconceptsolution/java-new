import java.util.Scanner;
public class JaggedArrayExample {
   public static void main(String args[])
   {
	   Scanner sc = new Scanner(System.in);
	   System.out.println("Enter row size");
	   int r = sc.nextInt();
	   int arr[][] = new int[r][];
	   for(int i=0;i<r;i++)
	   {
		   System.out.println("Enter column size");
		   int column = sc.nextInt();
		   arr[i] = new int[column];
		   for(int j=0;j<column;j++)
		   {
			   System.out.println("Enter element for "+i+j);
			   arr[i][j] = sc.nextInt();
			  
		   }
		   
	   }
	   for(int x[]:arr)
	   {
		   for(int y:x)
		   {
			   System.out.print(y);
		   }
		   System.out.println();
	   }
   }
}
