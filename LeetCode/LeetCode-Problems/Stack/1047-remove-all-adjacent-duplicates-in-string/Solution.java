class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> stack=new Stack<>();
        for(char ch:s.toCharArray()){
            if(!stack.empty()){
                if(ch==stack.peek()){
                    stack.pop();
                    continue;
                }
            }
            stack.push(ch);
        }
        StringBuilder sb = new StringBuilder();
        for (char ch : stack) {
            sb.append(ch);
        }
        String result = sb.toString();
        return result;
    }
}