class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<chars.length();i++){
            char ch=chars.charAt(i);
            map.put(ch,limits[i]);
        }int count=0;
        for(char ch:word.toCharArray()){
            if(map.containsKey(ch)){
                count++;
                map.put(ch,map.get(ch)-1);
                if(map.get(ch)==0){
                    map.remove(ch);
                }
            }
        }return count;
    }
}
