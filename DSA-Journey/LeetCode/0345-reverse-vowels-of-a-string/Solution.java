class Solution {
    static boolean isVowel(char ch){
        if(ch=='a'||ch=='A'||ch=='e'||ch=='E'||ch=='i'||ch=='I'||ch=='o'||ch=='O'||ch=='u'||ch=='U'){
           return true;
        }return false;
    }
    public String reverseVowels(String s) {
        char[] arr=s.toCharArray();
        int left=0,right=s.length()-1;
        while(left<=right){
            if(isVowel(arr[left])&&isVowel(arr[right])){
                char temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                left++;
                right--;
            }else if(isVowel(arr[left])&&!isVowel(arr[right])){
                right--;
            }else if(!isVowel(arr[left])&&isVowel(arr[right])){
                left++;
            }else{
                left++;
                right--;
            }
        }return new String(arr);
    }
}