class Solution {
    public int maxVowels(String s, int k) {
       int max=0;
       for(int i=0;i<k;i++){
         if(isVowel(s.charAt(i)))max++;
       } 
       int count=max;
       int i=k;
       while(i<s.length()){
        if(isVowel(s.charAt(i-k)))count--;
        if(isVowel(s.charAt(i)))count++;
        max=Math.max(max,count);
        if(max==k)return k;
        i++;
       }
       return max;
    }
    boolean isVowel(char c) {
        return c=='a'||c=='e'||c=='i'||c=='o'||c=='u';
    }
    
}