class Solution {
    public long findPermutationDifference(String s, String t) {
        HashMap<Character,ArrayDeque<Integer>> map=new HashMap<>();
        for(int i=0;i<t.length();i++){
            char c=t.charAt(i);
            if(!map.containsKey(c)){
                map.put(c,new ArrayDeque<>());
            }
            map.get(c).addLast(i);
        }long sum=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int j=map.get(ch).pollFirst();
            sum+=Math.abs(i-j);
        }return sum;
    }
}
