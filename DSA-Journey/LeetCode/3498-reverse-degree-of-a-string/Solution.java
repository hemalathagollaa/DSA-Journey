class Solution {
    public int reverseDegree(String s) {
        int sum=0;
        for(int ch=0;ch<s.length();ch++){
            sum+=(123-(int)s.charAt(ch))*(ch+1);
        }return sum;

    }
}