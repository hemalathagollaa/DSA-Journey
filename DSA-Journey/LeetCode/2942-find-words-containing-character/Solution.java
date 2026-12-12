class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        int n=words.length;
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            String s=words[i];
            for(char ch:s.toCharArray()){
                if(ch==x){
                    list.add(i);
                    break;
                }
            }
        }return list;
    }
}