import java.util.Scanner;
class ArrExample
{
   public static void main(String args[])
   {
      Scanner sc = new Scanner(System.in); 
      System.out.println("Enter size");
      int size = sc.nextInt();
      int digits[] = new int[size];
      for(int i=0;i<digits.length;i++)
      {
         System.out.println("enter element for "+i+ "index");
         digits[i]=sc.nextInt();
      }
     // System.out.println(digits[0]);
      int sum=0;
      int max=0;
      for(int i=0;i<digits.length;i++)
      {
         sum=sum+digits[i];
         if(max<digits[i])
            max=digits[i];
         System.out.println(digits[i]);
      }
      System.out.println("sum is "+sum);
      System.out.println("max is "+max);
   }


}