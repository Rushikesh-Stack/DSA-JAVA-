class Solution {
    public int[] nextGreaterElement(int[] num1, int[] num2) 
    {
        int n1=num1.length;
        int n2=num2.length;

        Stack<Integer> st=new Stack<>();
        HashMap<Integer, Integer> mp = new HashMap<>();

        for(int i=0;i<n2;i++)
        {
            while(!st.isEmpty() && num2[i]>st.peek())
            {
                int x=st.pop();
                mp.put(x, num2[i]);
            }
            st.push(num2[i]);
        }

        while(!st.isEmpty())
        {
            mp.put(st.pop(),-1);
        }

        int res[]=new int[n1];

        for(int i=0;i<n1;i++)
        {
            res[i]=mp.get(num1[i]);
        }

        return res;
    }
}