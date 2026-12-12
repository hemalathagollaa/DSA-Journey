class Solution {
    public String resultingString(String s) {
        Stack<Character> stack=new Stack<>();
        for(char ch:s.toCharArray()){
            if(!stack.empty()){
                if(Math.abs(ch-stack.peek())==1||Math.abs(ch-stack.peek())==25){
                    stack.pop();
                    continue;
                }
            }stack.push(ch);
        }if(stack.empty()){
            return "";
        } 
        StringBuilder sb=new StringBuilder();
        for(char val:stack){
            sb.append(val);
        }return sb.toString();
    }
}