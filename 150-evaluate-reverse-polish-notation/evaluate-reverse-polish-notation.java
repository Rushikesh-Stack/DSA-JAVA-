class Solution {
    public int evalRPN(String[] token) 
    {
        int n=token.length;
        Stack<Integer> st=new Stack<>();

        for(int i=0;i<n;i++)
        {
            if(token[i].equals("+") || token[i].equals("-") 
               || token[i].equals("*") || token[i].equals("/") )
               {
                  int b=(st.pop());
                  int a=(st.pop());

                  int res=0;

                  if(token[i].equals("+"))
                  {
                     res=a+b;
                  }
                  else if(token[i].equals("-"))
                  {
                    res=a-b;
                  }
                  else if(token[i].equals("*"))
                  {
                    res=a*b;
                  }
                  else if(token[i].equals("/"))
                  {
                    res=a/b;
                  }

                  st.push(res);

               }
               else
               {
                 st.push(Integer.parseInt(token[i]));
               }
        }

        return st.pop();
        
    }
}