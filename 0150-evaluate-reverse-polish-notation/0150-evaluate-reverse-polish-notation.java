class Solution {
    public static int ans(int a,int b,String oper){
        int res=0;
        switch(oper){
            case "/":
                if(b!=0)
                res=a/b;
                break;
            case "*":
                res=a*b;
                break;
            case "+":
                res=a+b;
                break;
            case "-":
                res=a-b;
                break;
        }
        return res;
    }
    public int evalRPN(String[] t) {
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<t.length;i++){
            if(!t[i].equals("+")&&!t[i].equals("-")&&!t[i].equals("*")&&!t[i].equals("/")){
                int n=(int)Integer.parseInt(t[i]);
                s.push(n);
            }else{
                int b=s.pop();
                int a=s.pop();
                int ss=ans(a,b,t[i]);
                s.push(ss);
            }
        }
        return s.peek();
    }
}