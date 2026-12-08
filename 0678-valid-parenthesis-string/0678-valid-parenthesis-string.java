class Solution {
    public boolean checkValidString(String s) {
        Stack<Integer> op = new Stack<>();
        Stack<Integer> st= new Stack<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '(') op.push(i);
            else if(ch == '*') st.push(i);
            else{
                if(!op.empty()) op.pop();
                else if(!st.empty()) st.pop();
                else return false;
            }
        }
            while(!op.empty()){
                if(st.empty()) return false;
                if(op.peek() < st.peek()){
                    op.pop();
                    st.pop();
                }
                else return false;
            }
        return true;
    }
}