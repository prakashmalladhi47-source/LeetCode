class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
            }

            else if(st.peek()==ch)
                st.pop();
            else
                st.push(ch);
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            char s5 = st.pop();
            sb.append(s5);

        } 
        return sb.reverse().toString();
    }
}