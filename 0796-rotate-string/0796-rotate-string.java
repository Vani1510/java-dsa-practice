class Solution {
    public boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()) {
            return false;
        }
        int n=s.length();
        char []ch=s.toCharArray();
        char []g=goal.toCharArray();
        for(int shift=0;shift<n;shift++){
            char top=ch[0];
            for(int i=1;i<s.length();i++){
                ch[i-1]=ch[i];
            }
            ch[n-1]=top;
            if(Arrays.equals(ch,g)){
                return true;
            }
        }
        return false;
    }
}