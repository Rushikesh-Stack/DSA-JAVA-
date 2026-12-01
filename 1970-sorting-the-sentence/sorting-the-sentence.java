class Solution {
    public String sortSentence(String s) 
    {
        int n=s.length();
        String []words=s.split(" ") ;

        String result[]=new String[words.length];

        for(int i=0;i<words.length;i++)
        {
           String word=words[i];

           int idx=word.charAt(word.length()-1)-'0';

           result[idx-1]=word.substring(0,word.length()-1);

        }

        return String.join(" ", result);
        
      
    }
}