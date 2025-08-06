import java.util.Scanner;
class CheckDivide
{
   public static void main(String args[])
   {
      String s = "";
      Scanner input = new Scanner(System.in);
      System.out.println("Enter number");
      int num=input.nextInt();
      if(num%3==0)
        s += "divisible by 3 ";
      if(num%5==0)
        s += "divisible by 5 ";
      if(num%9==0)
       s += "divisible by 9 ";
      System.out.println(s);
      if(s=="")
       System.out.println("not divisible by any");


  }

}