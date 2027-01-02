class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int smax= -1;
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c-'0'>=0 && c-'0'<=9){
                if(max<c-'0'){
                    smax=max;
                    max=c-'0';
                }
                else if(c-'0' < max && c-'0' > smax){
                    smax=c-'0';
                }
            }
        }
        return smax;
        
    }
}