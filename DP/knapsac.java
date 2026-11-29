import java.util.Arrays;

public class knapsac {

    // public static int solve(int val[],int wt[],int n,int w)
    // {
    //     if(n<=0 || w<=0)
    //     {
    //         return 0;
    //     }

    //     if(wt[n-1]<=w)
    //     {
    //         // Include
    //         int include=val[n-1] + solve(val, wt, n-1, w-wt[n-1]);
    //         // Exclude
    //         int exclude=solve(val, wt, n-1, w);

    //         return Math.max(include,exclude);
    //     }
    //     else{
    //         return solve(val, wt, n-1, w);
    //     }
    // }


    public static int solve(int val[],int wt[],int arr[][],int n,int w)
    {
        if(n<=0 || w<=0)
        {
            return 0;
        }

        if(arr[n][w]!=-1)
        {
            return arr[n][w];
        }
        if(wt[n-1]<=w)
        {
            // Include
            int include=val[n-1] + solve(val, wt,arr, n-1, w-wt[n-1]);
            // Exclude
            int exclude=solve(val, wt,arr, n-1, w);

            return arr[n][w]=Math.max(include,exclude);
        }
        else{
            return arr[n][w]=solve(val, wt,arr, n-1, w);
        }

        // return arr[n][w];
    }
    public static void main(String[] args) {
        // int val[]={15,14,10,45,30};
        // int wt[]={2,5,1,3,4};
        // int w=7;
        // int ans=solve(val,wt,wt.length,w);
        // System.out.println("Result: " + ans);


        int val[]={15,14,10,45,30};
        int wt[]={2,5,1,3,4};
        int w=7;
        int n=val.length;

        int arr[][]=new int[n+1][w+1];

        
        for (int i = 0; i <=n; i++) {
            Arrays.fill(arr[i], -1);
        }
        int ans=solve(val,wt,arr,wt.length,w);
        System.out.println("Result: " + ans);
    }
}
