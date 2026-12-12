class Solution {
    public int maxDepth(String s) {
        // int max=0;
        // Stack<Character> stack=new Stack<>();
        // for(char ch:s.toCharArray()){
        //     if(ch=='('){
        //         stack.push(ch);
        //     }else if(ch==')'){
        //         stack.pop();
        //     }else{
        //         continue;
        //     }
        //     max=Math.max(max,stack.size());
        // }
        // return max;
        int count=0;
        int max=0;
        for(char c: s.toCharArray()){
            if(c=='('){
                count++;
                max = Math.max(count,max);
            }
            if(c==')') count--;
        }
        return max;

    }
}