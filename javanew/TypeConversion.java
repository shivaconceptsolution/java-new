class TypeConversion
{
   public static void main(String args[])
   {
        String s = "12345";
        int a = Integer.parseInt(s);
        float b = Float.parseFloat(s);
        double c = Double.parseDouble(s);
        System.out.println("s"+s+"a="+a+"b="+b+ "c="+c);

       int a1=123;
       String s1 = ""+a1;
      // String s2 = ((Object)a1).toString();
        System.out.println(s1+ ","+s2);

   }

}