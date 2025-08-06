/* Program to check prime no without using third variable */

class CheckPrime
{
   public static void main(String args[])
   {
               int num,i;
               for(num=1;num<=50;num++)
               {
                    for(i=2;i<num;i++)
                    {
                          if(num%i==0)
                             break;
                    }
                    if(num==i)
                    System.out.println(num);

               }
                 

   }


}