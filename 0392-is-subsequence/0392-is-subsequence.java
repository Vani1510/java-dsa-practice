class Solution {
    public boolean isSubsequence(String s, String t) {
        if(s.length()==0){
            return true;
        }
        char a[]=t.toCharArray();
        char b[]=s.toCharArray();
        int j=0;
        for(int i=0;i<a.length;i++){
            if(a[i]==b[j]){
                j++;
            }
            if(j==b.length){
                return true;
            }
        }
        return false;
    }
}