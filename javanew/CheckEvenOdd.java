import java.util.Scanner;
class CheckEvenOdd
{
    public static void main(String args[])
    {
        int a=100,b=20,c=30;
        switch(a/b)
        {
           case 0:
           switch(b/c)
           {
                case 0:
                System.out.println("c is greatest");
                break;
                default:
                 System.out.println("b is greatest");
                 break;
             }
            break;
            default:
             switch(a/c)
              {
                case 0:
                System.out.println("c is greatest");
                break;
                default:
                 System.out.println("a is greatest");
                 break;
              }
            break;

        }


    }


}