class StringArr
{
    public static void main(String args[])
    {
         String arr1[]={"aashish","mayank"};
        for(int index=0;index<arr1.length;index++)
        {
          String arr = arr1[index];
          for(int i=0;i<arr.length();i++)
         {
             boolean flag=true;
             for(int k=0;k<i;k++)
             {
                   if(arr.charAt(i)==arr.charAt(k))
                   {
                      flag=false;
                      break;
                    }
             }
              
             int c=1;
             for(int j=i+1;j<arr.length() && flag;j++)
             {
                    if(arr.charAt(i)==arr.charAt(j))
                    {
                       c++;
                    }
             }
             if(flag)
             System.out.println(arr.charAt(i) + " REPEAT "+c+" Times");
           }
         }



     }


}