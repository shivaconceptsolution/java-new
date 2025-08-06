class NestedLoop
{
    public static void main(String args[])
    {
       for(int i=1;i<=5;i++)
          {
               char ch='A';
               for(int j=1;j<=6-i;j++)
               {
                     if(j%2!=0)
                        System.out.print(ch);
                     else
                      {
                        int asc= ch+32;
                        System.out.print((char)asc);
                        ch++;
                      }
 
               }
               System.out.println();
           }

   }


}