class CheckVC
{
   public static void main(String args[])
   {
        char ch1='x';
        String s = "";
        int asc = ch1;
        char ch =(char)((asc>=65 && asc<=90)?asc+32:asc);
        if(ch=='a')
        {
           s= "Vowel";
        }
        else
        {
            if(ch=='e')
            {
                s = "Vowel";
            }
           else
            {
                 if(ch=='i')
                 {
                      s = "Vowel";
                 }
                 else
                 {
                    if(ch=='o')
                    {
                        s = "Vowel";
                    }
                    else
                    {
                        if(ch=='u')
                        {
                           s = "Vowel";
                        }
                        else
                        {
                            s = "Consonent";
                        }

                    }
                 }
   
            }

        }
      
        System.out.println(s);
        System.out.println(String.format("%.4f",2.34567899));


   }


}