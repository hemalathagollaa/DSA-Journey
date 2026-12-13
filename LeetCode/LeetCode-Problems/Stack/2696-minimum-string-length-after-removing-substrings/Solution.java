class Solution {
    public int minLength(String s) {
     Stack<Character> stack=new Stack<>();
     for(char ch:s.toCharArray()){
        if(!stack.empty()){
            if(ch=='B'&&stack.peek()=='A'||ch=='D'&&stack.peek()=='C'){
            stack.pop();
            continue;
        }
        }
        stack.push(ch);
     }
     return stack.size();
    }
}