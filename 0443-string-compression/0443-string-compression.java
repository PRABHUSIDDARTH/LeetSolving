class Solution {
    public int compress(char[] chars) {
        int r=0, w=0;
        while(r<chars.length){
            char c = chars[r];
            int count=0;
            while(r<chars.length && chars[r]==c){
                count++;
                r++;
            }
            chars[w++]=c;
            if(count>1){
                for(char ch:Integer.toString(count).toCharArray()){
                    chars[w++]=ch;
                }
            }         

        }
        return w;
    }
}