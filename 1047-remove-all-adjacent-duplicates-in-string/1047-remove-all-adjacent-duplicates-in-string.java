class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> stack=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
            if(!stack.isEmpty() && c==stack.peek()){
            
                stack.pop();
            }
            else{
        stack.push(c);
    }}
    for(char c:stack){
        sb.append(c);
    }
    return sb.toString();
}}