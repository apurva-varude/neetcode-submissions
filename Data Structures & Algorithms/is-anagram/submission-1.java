class Solution {
    public boolean isAnagram(String s, String t) {
    //         char[] ch=new char[26];
    //         for(int i=0;i<s.length();i++)
    //         {
    //             char c=s.charAt(i);
    //             ch[c-'a']++;
    //         }
    //         for(int j=0;j<t.length();j++)
    //         {
    //             char c=t.charAt(j);
    //             ch[c-'a']--;
    //         }
    //         for(int i=0;i<26;i++)
    //         {
    //             if(ch[i]!=0)
    //             {
    //                 return false;
    //             }
    //         }
    // return true;



        char[] ch=s.toCharArray();
        char[] ch1=t.toCharArray();

         Arrays.sort(ch);
         Arrays.sort(ch1);

         if(Arrays.equals(ch,ch1))
         {
            return true;
         }   
         else
         {
            return false;
         }
    }
}
