public class binary_Str {

    // public static void  solve(String emp,int n1,int n,StringBuilder sb)
    // {
    //     if(emp.length()==n)
    //     {
    //         sb.append(emp);
    //         System.out.println(emp);
    //         return;
    //     }

    //     // // if(emp.charAt(n1-1)=='1')
    //     // // {
    //     //     emp=emp+'0';
    //     // // }

    //     solve(emp+'0', n1+1, n, sb);
    //     // // if(emp.charAt(n1-1)=='0')
    //     // // {
    //     //     emp=emp+'1';
    //     // // }
    //     solve(emp+'1', n1+1, n, sb);
        

    // }




    public static void solve(String emp,String str,int idx,int n,StringBuilder sb)
    {
        if(idx==n)
        {
            sb.append(emp);
            System.out.println(emp);
            return;
        }

        // Include
        solve(emp + str.charAt(idx), str, idx+1, n, sb);
        solve(emp, str, idx+1, n, sb);
    }
    public static void main(String[] args) {
        // String emp="";
        // int n=2;
        // int n1=1;

        // StringBuilder sb=new StringBuilder();

        // solve("1",n1,n,sb);
        // solve("0",n1,n,sb);

        // System.out.println(sb.toString());



        // print all the substring

        String emp="";
        String str="abc";
        int idx=0;
        int n=str.length();
        StringBuilder sb=new StringBuilder();

        solve(emp,str,idx,n,sb);


    }
}
