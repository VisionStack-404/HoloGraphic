class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int count =0;
        int index=0;
        int i =0;
        while(i<n){
            int j =i;
            while(j<n && chars[j] == chars[i]){
                j++;
            }
            chars[index++]=chars[i];
            
             int s= j-i;
             if(s > 1){
                String st = String.valueOf(s);
                for(char c:st.toCharArray()){
                    chars[index++]=c;
                }
             }
             
            i=j;
        }
        
         return index;
    }
}