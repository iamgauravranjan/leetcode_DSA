class Solution {
    public String removeKdigits(String num, int k) {

        if(num.length()==k)return "0";

        Stack<Integer>st=new Stack<>();

        for(int i=0;i<num.length();i++){

            char ch=num.charAt(i);

            int a= ch-'0';

            while(!st.isEmpty()&& a<st.peek() && k>0){
            st.pop();
            k--;
            
            }
            st.push(a);
        }

       while(k>0&&!st.isEmpty()){

        st.pop();
        k--;
       }

       StringBuilder sb = new StringBuilder();

        for (int el : st) {
             sb.append(el);
        }
         while (sb.length() > 0 && sb.charAt(0) == '0') {
            sb.deleteCharAt(0);
        }


    String result = sb.toString();

    if(result=="")return "0";
       

        return result;

    }
}