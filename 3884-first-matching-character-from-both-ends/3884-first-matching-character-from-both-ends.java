class Solution {
    public int firstMatchingIndex(String s) {
        int l=0;
        while(l<=s.length()-l-1){
            if(s.charAt(l)==s.charAt(s.length()-l-1))return l;
            l++;
        }
        return -1;
    }
}