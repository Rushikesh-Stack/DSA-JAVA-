class Solution {

    public static boolean isVowel(char ch)
    {
        return ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U' ||
        ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'; 
    }
    
    public String sortVowels(String str) {
        
        int n=str.length();
        char ch[]=str.toCharArray();
        int freq[]=new int[128];

        for(int i=0;i<n;i++)
        {
            if(isVowel(str.charAt(i)))
            {
                freq[str.charAt(i)]++;
            }
        }

        int idx=0;

        for(int i=0;i<n;i++)
        {
            if(isVowel(ch[i]))
            {
                while(idx < 128 && freq[idx]==0)
                {
                    idx++;
                }

                ch[i]=(char)idx;
                freq[idx]--;
            }
        }

        return new String(ch);
    }
}