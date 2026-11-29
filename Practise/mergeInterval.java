import java.util.*;

public class mergeInterval {

    public static int [][] solve(int interval[][])
    {
        ArrayList<int []>res=new ArrayList<>();

        Arrays.sort(interval,Comparator.comparingDouble(o->o[0]));
        // Arrays.sort(intervals,Comparator.comparingDouble(o->o[0]));

        int first=interval[0][0];
        int last=interval[0][1];

        for(int i=1;i<interval.length;i++)
        {
            if(last>interval[i][0])
            {
                last=Math.max(last,interval[i][1]);
            }
            else{
                res.add(new int[]{first,last});
                first=interval[i][0];
                last=interval[i][1];
            }
        }

        res.add(new int[]{first,last});

        return res.toArray(new int[res.size()][]);

    }
    public static void main(String[] args) {
        // Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
        // Output: [[1,6],[8,10],[15,18]]

        int interval[][]={{1,3},{2,6},{8,10},{15,18}};

        // System.out.println("hello Sabaz");

        int[][] ans=solve(interval);

        for(int[] aa:ans)
        {
            System.out.println(Arrays.toString(aa));
        }
    }
}
