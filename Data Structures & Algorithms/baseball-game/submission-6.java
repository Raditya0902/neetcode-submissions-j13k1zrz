class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        int res = 0;
        for(String op: operations){
            if(op.equals("+")){
                int a = st.pop();
                int b = st.peek();
                st.push(a);
                st.push(a + b);
                res += st.peek();
            }else if(op.equals("D")){
                st.push(2 * st.peek());
                res += st.peek();
            }else if(op.equals("C")){
                res -= st.pop();
            }else{
                st.push(Integer.parseInt(op));
                res += st.peek();
            }
        }
        return res;
    }
}