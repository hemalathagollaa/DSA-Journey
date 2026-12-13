class Solution {
    public int minAddToMakeValid(String s) {
        // int count=0;
        // Stack<Character> stack=new Stack<>();
        // for(char ch:s.toCharArray()){
        //     if(ch=='('){
        //         stack.push(ch);
        //     }else{
        //         if(stack.empty()){
        //             count++;
        //         }else{
        //             stack.pop();
        //         }
        //     }
        // }int val=count+stack.size();
        // return val;
                int open = 0;
        int ans = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                open++;
            } else {
                if (open > 0) {
                    open--;
                } else {
                    ans++;
                }
            }
        }

        return ans + open;

    }
}