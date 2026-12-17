class Solution {
    public boolean isValid(String s) {

        Stack<Character> st1=new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c=='('||c=='{'||c=='[')
            {
                st1.push(c);
            }
            else
            {
                if(st1.empty())
                {
                    return false;
                }
                
                    else if(st1.peek()=='(' && c==')' ||st1.peek()=='[' && c==']' ||st1.peek()=='{' && c=='}')
                    {
                        st1.pop();
                }else
                {return false;}
                
            }
        }
        return st1.empty();
        
    }
}
