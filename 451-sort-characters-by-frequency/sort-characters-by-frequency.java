class Solution {
    public String frequencySort(String s) {
        
        int n=s.length();
        int freq[]=new int[128];
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<n;i++)
        {
            freq[s.charAt(i)]++;
        }

        int max=0;
        for(int i=1;i<128;i++)
        {
            if(freq[i]>max)
            {
                max=freq[i];
            }
        }

        for(int i=max;i>=1;i--)
        {
            for(int j=0;j<128;j++)
            {
                if(freq[j]==i)
                {
                    for(int k=0;k<i;k++)
                    {
                        sb.append((char) j);
                    }
                }
            }
        }

        return new String(sb);
    }
}