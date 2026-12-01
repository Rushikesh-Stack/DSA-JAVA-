class Solution {
    public String defangIPaddr(String addr) 
    {

       int n=addr.length();

       StringBuilder sb=new StringBuilder();

       for(int i=0;i<n;i++)
       {
          if(addr.charAt(i)=='.')
          {
            sb.append("[.]");
          }
          else{
            sb.append(addr.charAt(i));
          }
       }
       return new String(sb);
       
    }
}