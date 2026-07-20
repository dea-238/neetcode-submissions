class Solution {
    public String decodeString(String s) {
        Stack<Integer> countS= new Stack<>();
        Stack<String> stringS= new Stack<>();
        StringBuilder res=new StringBuilder();
        int k=0;

        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                k=k*10+(c-'0');
            }
            else if(c=='['){
                stringS.push(res.toString());
                countS.push(k);
                res=new StringBuilder();
                k=0;
            }
            else if(c==']'){
                String t=res.toString();
                int count=countS.pop();
                res=new StringBuilder(stringS.pop());
                for(int i=0;i<count;i++){
                    res.append(t);
                }
            }
            else{
                res.append(c);
            }
        }
        return res.toString();
    }
}