class Solution {
    public boolean isAnagram(String s, String t) {
     

        /*if (s.length() != t.length())
            return false;

        char[] a = s.toCharArray();
        char[] b = t.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a, b);not a optimal approach ,more t.c*/
        /*HashMap<Character,Integer> map1=new HashMap<>();
        HashMap<Character,Integer> map2=new HashMap<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(map1.containsKey(ch)){
                int ev=map1.get(ch);
                map1.put(ch,ev+1);
            }else{
                map1.put(ch,1);
            }
        }
        for(int i=0;i<n;i++){
            char ch=t.charAt(i);
            if(map2.containsKey(ch)){
                int ev=map2.get(ch);
                map2.put(ch,ev+1);
            }else{
                map2.put(ch,1);
            }
        }if(map1.equals(map2)){
            return true;
        }return false; this is also not optimal moore s.c*/
        HashMap<Character,Integer> map=new HashMap<>();
        int n=s.length();
        if(s.length()!=t.length()){
            return false;
        }
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                int ev=map.get(ch);
                map.put(ch,ev+1);
            }else{
                map.put(ch,1);
            }
        }
        for(int i=0;i<n;i++){
            char ch=t.charAt(i);
            if(map.containsKey(ch)){
                int ev=map.get(ch);
                map.put(ch,ev-1);
            }else{
                map.put(ch,-1);
            }
        }for(int i:map.values()){
            if(i!=0){
                return false;
            }
        
        }return true;
    }
}
   
 
    
