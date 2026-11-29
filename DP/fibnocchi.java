

public class fibnocchi {

    // public static int solve(int n)
    // {
    //     if(n==1)
    //     {
    //         return 0;
    //     }

    //     if(n==2)
    //     {
    //         return 1;
    //     }

    //     return solve(n-1)+solve(n-2);
    // }


    // public static int solve(int arr[],int n)
    // {
    //    if(n<=2)
    //    {
    //     return arr[n-1];
    //    }

    //    if(arr[n-1]==-1)
    //    {
    //     int aa=solve(arr, n-1)+solve(arr, n-2);
    //     arr[n-1]=aa;
    //    }
       

       

    //    return arr[n-1];
    // }



    public static int solve(int arr[],int n)
    {
        if(n<=2)
        {
            return arr[n-1];
        }

        for(int i=2;i<n;i++)
        {
            arr[i]=arr[i-1]+arr[i-2];
        }

        return arr[n-1];
    }
    public static void main(String args[])
    {
        int a=0;
        int b=1;

        // int n=5;

        // int ans=solve(n);
        // System.out.println("Result: "+ ans);


        // int arr[]=new int[n];
        // Arrays.fill(arr,-1);

        // arr[0]=0;
        // arr[1]=1;
        
        // int ans=solve(arr,n);
        // System.out.println("Result: "+ ans);


        // Tabulation 

        int n=5;
        int arr[]=new int[n];
        arr[0]=0;
        arr[1]=1;

        int ans=solve(arr,n);
        System.out.println("Result111. : "+ ans);
    }
}
