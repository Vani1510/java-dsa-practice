class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<asteroids.length;){
           if (stack.isEmpty() || Math.signum(stack.peek()) == Math.signum(asteroids[i]) || (stack.peek() < 0 && asteroids[i]> 0)) {
                stack.push(asteroids[i]);
                i++;}
                else {
                    if(Math.abs(stack.peek())>Math.abs(asteroids[i])){
                        i++;
                    }
                    else if(Math.abs(stack.peek())<Math.abs(asteroids[i])){
                        stack.pop();
                    }
                    else{
                        stack.pop();
                        i++;
                    }
                }
            }
            int[] ans = new int[stack.size()];
        for (int i = stack.size() - 1; i >= 0; i--) {
            ans[i] = stack.pop();
        }
        return ans;

        

    }
}