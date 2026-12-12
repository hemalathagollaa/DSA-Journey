class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n=shifts.length;
        char[] arr=s.toCharArray();
        long total=0;
        for(int i=n-1;i>=0;i--){
            total=(total+shifts[i])%26;
            int org=arr[i]-'a';
            arr[i]=(char)('a'+(org+total)%26);
        }
        return new String(arr);
    }
}