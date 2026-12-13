class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> stack1=new Stack<>();
        Stack<Character> stack2=new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch=='#'){
                if(!stack1.empty()){
                stack1.pop();
                }
                continue;
            }
            stack1.push(ch);
        }for(char ch:t.toCharArray()){
            if(ch=='#'){
                if(!stack2.empty()){
                stack2.pop();
                }
                continue;
            }
            stack2.push(ch);
        }
       return stack1.equals(stack2);
    }
}