class Solution {
    public String makeGood(String s) {
        Stack<Character> stack=new Stack<>();
        for(char ch:s.toCharArray()){
            if(!stack.empty()){
                if(Character.isUpperCase(ch)){
                    if(ch+32==stack.peek()){
                        stack.pop();
                        continue;
                    }
                }else{
                    if(ch-32==stack.peek()){
                        stack.pop();
                        continue;
                    }
                }
            }stack.push(ch);
        }
        StringBuilder sb=new StringBuilder();
        for(char ch:stack){
            sb.append(ch);
        }
        String res=sb.toString();
        return res;
    }
}