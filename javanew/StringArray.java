class Stringarray
{
   public static void main(String args[])
   {
       String arr[] = {"INDIA","USA","CHINA","JAPAN"};
       for(int i=0;i<arr.length;i++) //i=1
       { 
           String s = arr[i]; //USA
           String result="";
           for(int j=s.length()-1;j>=0;j--)
           {
               result+=s.charAt(j);
           }
           System.out.println(result);

       }

       for(int i=arr.length-1;i>=0;i--)
       {
            System.out.println(arr[i]);
       }

   }
   

}