class Solution {
    public int findPermutationDifference(String s, String t) {
    //   int sum=0;
    //   HashMap<Character,Integer> map=new HashMap<>();
    //   for(int i=0;i<s.length();i++){
    //     map.put(s.charAt(i),i);
    //   }for(int i=0;i<t.length();i++){
    //     int val=map.get(t.charAt(i));
    //     sum+=Math.abs(val-i);
    //   }return sum;

    //above solution having 2 ms tc ,so we re using brute force for less tc
            int n1=s.length();
        int n2=t.length();
        int sum=0;
        for(int i=0;i<n1;i++){
            char ch1=s.charAt(i);
            for(int j=0;j<n2;j++){
                if(ch1==t.charAt(j)){
                    sum+=Math.abs(i-j);
                }
            }
        }
        return sum;

    }
}