class Solution {
    public int maxPower(String s) {
        int i =0;
        int count=0;
        while(i<s.length()){
            int j =i;
            while(j<s.length() && s.charAt(j) == s.charAt(i)){
                j++;
            }
            int e=j-i;
            count = Math.max(count,e);
            i =j;
        }
        return count;
    }
}