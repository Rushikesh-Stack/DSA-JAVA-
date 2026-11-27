class Solution {
    public String reverseVowels(String s) 
    {
        char ch[]=s.toCharArray();

        int low=0;
        int high=ch.length-1;

        while(low<high)
        {
           while(low<high && !isVowel(ch[low]))
           {
              low++;
           }

            while(low<high && !isVowel(ch[high]))
           {
              high--;
           }

           char temp = ch[low];
           ch[low] = ch[high];
           ch[high] = temp;

           low++;
           high--;

        } 

        return new String(ch);
    }

    static boolean isVowel(char ch)
    {
        return ch == 'a' || ch == 'e' || ch == 'i' ||
           ch == 'o' || ch == 'u' ||
           ch == 'A' || ch == 'E' || ch == 'I' ||
           ch == 'O' || ch == 'U';
    }
}