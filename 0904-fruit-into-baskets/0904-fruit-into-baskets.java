class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer,Integer> map=new LinkedHashMap<>();
        int left=0;
        int max=0;
        for(int i=0;i<fruits.length;i++){
            map.put(fruits[i],map.getOrDefault(fruits[i],0)+1);
            if(map.size()>2){
                int count=map.get(fruits[left])-1;
                if(count==0){
                map.remove(fruits[left]);}
                else{
                    map.put(fruits[left],count);
                }
                left++;
            }
            max=Math.max(max,i-left+1);
        }
        return max;
    }
}