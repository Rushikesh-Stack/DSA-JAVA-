class Solution {
    public boolean checkIfPangram(String sent) {
       int n= sent.length();

       int freq[]=new int[26];

       for(int i=0;i<n;i++)
       {
          int idx=sent.charAt(i)-'a';
          freq[idx]++;
       }

       for(int i=0;i<freq.length;i++)
       {
           if(freq[i]==0)
           {
             return false;
           }
       }

       return true;
    }
}