class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<>();
        for(String op:operations){
            if(op.equals("C")){
              st.pop();
            }else if(op.equals("D")){
                int top=st.peek();
                top=2*top;
                st.push(top);
            }else if(op.equals("+")){
                int f=st.pop();
                int s=st.peek();
                int score=f+s;
                st.push(f);
                st.push(score);
            }else{
                st.push(Integer.parseInt(op));
            }
        }
        int ts=0;
        for(int sc:st){
            ts+=sc;
        }return ts;
    }
}
/*using array
class Solution {
    public int calPoints(String[] operations) {
        int[] arr = new int[operations.length];
        int i = 0;

        for (String s : operations) {
            if (s.equals("+")) {
                arr[i] = arr[i - 1] + arr[i - 2];
                i++;
            }
            else if (s.equals("D")) {
                arr[i] = 2 * arr[i - 1];
                i++;
            }
            else if (s.equals("C")) {
                i--;
            }
            else {
                arr[i] = Integer.parseInt(s);
                i++;
            }
        }

        int sum = 0;
        for (int j = 0; j < i; j++)
            sum += arr[j];

        return sum;
    }
}*/