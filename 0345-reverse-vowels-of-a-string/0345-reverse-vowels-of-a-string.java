class Solution {
    public String reverseVowels(String st) {
        char[] s=st.toCharArray();
        int i=0;
        int j=st.length()-1;
        while (i < j) {
            while (i < j && !isVowel(s[i])) i++;
            while (i < j && !isVowel(s[j])) j--;
            char c = s[i];
            s[i] = s[j];
            s[j] = c;
            i++;
            j--;
        }
        return new String(s);
    }
    boolean isVowel(char c){
        c=Character.toLowerCase(c);
        return c=='a'||c=='i'||c=='e'||c=='o'||c=='u';
    }
}