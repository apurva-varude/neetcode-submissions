class Solution {
    public boolean isPalindrome(String s) {
        String temp="";
        String rev="";
        for(int i=0;i<=s.length()-1;i++)
        {
            char c=s.charAt(i);
            if(Character.isLetterOrDigit(c))
            {
                temp+=Character.toLowerCase(c);
            }
        }
        for(int i=s.length()-1;i>=0;i--)
        {
            char c=s.charAt(i);
            if(Character.isLetterOrDigit(c))
            {
                rev+=Character.toLowerCase(c);
            }
        }

        if(rev.equals(temp))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}
