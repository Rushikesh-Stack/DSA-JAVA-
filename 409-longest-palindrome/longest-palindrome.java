class Solution {
    public int longestPalindrome(String s) 
    {
        int n=s.length();
        int freq[]=new int[128];
        int n1=freq.length;

        for(int i=0;i<n;i++)
        {
            freq[s.charAt(i)]++;
        }

        StringBuilder left = new StringBuilder();
        StringBuilder right = new StringBuilder();
        StringBuilder middle = new StringBuilder();

        boolean middleAdded=false;

        for(int i=0;i<n1;i++)
        {
            if(freq[i]>0 && freq[i]%2==0)
        {
            for(int j=0;j<freq[i]/2;j++)
            {
                left.append((char)i);
                right.append((char)i);
            }
        }
        if (freq[i] % 2 != 0) 
        {
            for(int j=0;j<freq[i]/2;j++)
            {
                 left.append((char)i);
                right.append((char)i);
            }

        if(!middleAdded)
        {
            middle.append((char)i);
            middleAdded=true;
        }
        }
        }

        String palindrome=left.toString() + middle.toString() + right.reverse().toString();

        return palindrome.length();

    }
}