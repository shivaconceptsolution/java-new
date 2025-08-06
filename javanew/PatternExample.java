/*
A B C D E
  B C D E
    C D E
      D E
        E
*/

class PatternExample
{

public static void main(String args[])
{

for(int i=1;i<=5;i++)  //2
{
   char ch='A';
   for(int k=1;k<i;k++) //
   {
        System.out.print(" ");
        ch++;
   }
   for(int j=1;j<=6-i;j++)
   {
       System.out.print(ch++);
   }
System.out.println();
}
    

}

}
