class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        // StringBuilder sb=new StringBuilder();
        // for(int i=0;i<n;i++){
        //     char ch=s.charAt(i);
        //    if(Character.isDigit(ch)){
        //     sb.append((char)(sb.charAt(i-1)+ch-'0'));
        //    }else{
        //     sb.append(ch);
        //    }
        // }return sb.toString();
        


        //char array approach way more better than stringbuilder one
        //and also in this question the number is only at even positions ,in index form it is odd position 
        char[] arr=s.toCharArray();
        for(int i=1;i<n;i+=2){
            arr[i]=(char)(arr[i-1]+arr[i]-'0');
        }return new String(arr);
    }
}