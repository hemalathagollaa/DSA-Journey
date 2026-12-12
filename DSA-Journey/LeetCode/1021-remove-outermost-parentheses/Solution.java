class Solution {
    public String removeOuterParentheses(String s) {StringBuilder sb=new StringBuilder();
    Stack<Character> stack=new Stack<>();
        for(char ch:s.toCharArray()){
            if(!stack.empty()){
            if(ch=='('){
                stack.push(ch);
            }else{
                stack.pop();
                if(stack.empty()){
                    continue;
                }
            }
            sb.append(ch);
            }else{
                stack.push(ch);
            }

        }
        String res=sb.toString();
        return res;
    }
}