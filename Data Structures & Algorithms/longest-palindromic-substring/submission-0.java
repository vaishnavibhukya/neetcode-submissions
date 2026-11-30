class Solution {
    public String longestPalindrome(String s) {
        if(s==null && s.length()<1){
            return "";
        }
        int n =s.length();
        String str = "";
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(palin(s , i , j)){
                    if((j-i+1)>str.length()){
                        str=s.substring(i , j+1);
                    }
                }
            }
        }
        return str;
        
    }
    private boolean palin(String s , int left , int right){
        while(left<right){
        if(s.charAt(left) != s.charAt(right)){
            return false;
        }
        left++;
        right--;

        }
        return true;
    }

}
