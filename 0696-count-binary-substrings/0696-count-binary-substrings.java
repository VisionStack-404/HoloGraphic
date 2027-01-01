class Solution {
    public int countBinarySubstrings(String s) {
       int i =0;
       int prv=0,ans=0;
       while(i<s.length()){
          int j =i;
          while(j<s.length() && s.charAt(j) == s.charAt(i)){
            j++;
          }
          int count = j-i;
            ans += Math.min(prv,count);
            prv = count;
            i=j;
       }
       return ans;
    }
}