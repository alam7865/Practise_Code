import java.util.*;
public class climb_stair {

    // public static int solve(int n)
    // {
    //     if(n<0)
    //     {
    //         return 0;
    //     }

    //     if(n==0)
    //     {
    //         return 1;
    //     }

    //     return solve(n-1)+solve(n-2);
    // }



    public static int solve(int arr[],int n)
    {
        if(n<0)
        {
            return 0;
        }

        if(n==0)
        {
            return 1;
        }
        if(arr[n-1]!=-1)
        {
            return arr[n-1];
        }

        if(arr[n-1]==-1)
        {
            int aa=solve(arr, n-1)+solve(arr, n-2);
            arr[n-1]=aa;
        }

        return arr[n-1];
        
    }
    public static void main(String[] args) {
        // int n=5;

        // int ans=solve(n);
        // System.out.println("Result: "+ans);


        int n=4;

        int arr[]=new int[n];
        Arrays.fill(arr,-1);
        int ans=solve(arr,n);

        System.out.println("Result: "+ ans);
    }
}
