class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        Stack<Integer> set=new Stack<>();
        int n=temperatures.length;
        int res[]=new int[n];

        for(int idx=n-1;idx>=0;idx--){

            while(!set.isEmpty() && temperatures[idx]>=temperatures[set.peek()]){
                set.pop();
            }
            if(!set.isEmpty()){
                res[idx]=set.peek()-idx;
            }
            set.push(idx);
            }
        
        return res;


        
        
    }
}

