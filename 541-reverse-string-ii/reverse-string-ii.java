class Solution {
    public String reverseStr(String s, int k) 
    {
        int n=s.length();
        char ch[]=s.toCharArray();

        for(int i=0;i<n-1;i+=2*k)
        {
            int low=i;
            int high=Math.min(i+k-1, n-1);
            while(low<=high)
            {
            char temp=ch[low];
            ch[low]=ch[high];
            ch[high]=temp;

            low++;
            high--;
            }
        }

        return new String(ch);
        
    }
}