class Solution {
    public boolean isIsomorphic(String s, String t) {
         if(s.length()!=t.length()){
            return false;
        }
        // HashMap<Character,Character> map1=new HashMap<>();
        // HashMap<Character,Character> map2=new HashMap<>();
        // int n=s.length();
        // for(int i=0;i<n;i++){
        //     char ch1=s.charAt(i);
        //     char ch2=t.charAt(i);
        //     if(map1.containsKey(ch1)&&map1.get(ch1)!=ch2){
        //         return false;
        //     }
        //     if(map2.containsKey(ch2)&&map2.get(ch2)!=ch1){
        //         return false;
        //     }
        //     map1.put(ch1,ch2);
        //     map2.put(ch2,ch1);
        // }
        // return true;
        
        int[] mapS = new int[256];
        int[] mapT = new int[256];

        for (int i = 0; i < s.length(); i++) {
            char charS = s.charAt(i);
            char charT = t.charAt(i);

            if (mapS[charS] != mapT[charT]) {
                return false;
            }

            mapS[charS] = i + 1;
            mapT[charT] = i + 1;
        }

        return true;
    }
}