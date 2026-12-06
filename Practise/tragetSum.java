import java.util.*;

public class tragetSum {

    // public static boolean solve(int arr[],int n,int sum)
    // {
    //     if(sum==0)
    //     {
    //         return true;
    //     }

    //     if(n==0)
    //     {
    //         if(sum==0)
    //         {
    //             return true;
    //         }

    //         return false;
    //     }

    //     if(arr[n-1]<=sum)
    //     {
    //         // include
    //         return solve(arr, n-1, sum-arr[n-1]) || solve(arr, n-1, sum);
    //     }
    //     // else{
    //         return solve(arr, n-1, sum);
    //     // }
    // }


    public static boolean solve(int arr[],int n,int sum,int dp[][])
    {
        if(sum==0)
        {
            return true;
        }

        if(n==0)
        {
            return false;
        }

        if(dp[n][sum]!=-1)
        {
            return dp[n][sum]==1;
        }
        if(arr[n-1]<=sum)
        {
            // include
            boolean include=solve(arr, n-1, sum-arr[n-1], dp);
            // Exclude
            boolean exclude=solve(arr, n-1, sum, dp);

            dp[n][sum]=(include || exclude)?1:0;
        }
        else{
            dp[n][sum]=solve(arr, n-1, sum, dp)?1:0;
        }

        return dp[n][sum]==1;
        
    }
    public static void main(String[] args) {
    //    int arr[] = {3, 34, 4, 12, 5, 2};
    //    int sum = 30;

    //    boolean ans=solve(arr,arr.length,sum);

    //    System.out.println("Result: " + ans);

    // ===================================================
    

    int arr[] = {3, 34, 4, 12, 5, 2};
    int sum = 9;
    int n=arr.length;
    int dp[][]=new int[n+1][sum+1];

    for(int a[]:dp)
    {
        Arrays.fill(a,-1);
    }

    boolean ans=solve(arr, n, sum,dp);

    System.out.println("Result: " + ans);

    }
}
