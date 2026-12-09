
class Solution {
    public int maxVowels(String s, int k) {

        int n = s.length();
        int max = 0;
        int cnt=0;

        // Calculate vowels in the first window
        for(int i=0;i<k;i++)
        {
            char ch=s.charAt(i);

             if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                cnt++;
            }

        }

         max=cnt;
        //Slide the window
        for(int i=k;i<n;i++)
        {
            //Remove outgoing char
            char left=s.charAt(i-k);
             if (left == 'a' || left == 'e' || left == 'i' ||
                left == 'o' || left == 'u') {
                cnt--;
            }

            char right = s.charAt(i);
            //Add incoming char
              if (right == 'a' || right == 'e' || right == 'i' ||
                right == 'o' || right == 'u') {
                cnt++;
            }

             max = Math.max(max, cnt);

        }



        return max;
    }
}
