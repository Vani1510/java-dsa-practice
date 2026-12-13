class Solution {
    public int findKthPositive(int[] arr, int k) {
        Set<Integer> set=new HashSet<>();
        int max=0;
        for(int num:arr){
            set.add(num);
            max=Math.max(max,num);
        }
        for(int i=1;i<=max;i++){
            if(!set.contains(i)){
                k--;
                if(k==0){
                    return i;
                }
            }
        }
        return max+k;
    }
}