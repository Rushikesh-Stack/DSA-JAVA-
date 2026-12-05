
class Solution {
    public String customSortString(String order, String s)
    {
        int n1 = order.length();
        int n2 = s.length();

        int low = 0;
        int high = 0;

        StringBuilder sb = new StringBuilder();
        boolean visited[] = new boolean[n2];

        while(low < n1)
        {
            high = 0;

            while(high < n2)
            {
                if(order.charAt(low) == s.charAt(high) && !visited[high])
                {
                    sb.append(s.charAt(high));
                    visited[high] = true;
                }

                high++;
            }

            low++;
        }

        // Append remaining characters
        for(int i = 0; i < n2; i++)
        {
            if(!visited[i])
            {
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }
}
