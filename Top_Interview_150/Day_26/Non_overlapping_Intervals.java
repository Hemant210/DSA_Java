package Top_Interview_150.Day_26;

import java.util.Arrays;

public class Non_overlapping_Intervals {
    public static int eraseOverlapIntervals(int[][] intervals) {
        int ans = 0;

        Arrays.sort(intervals, (a, b) -> (a[1] - b[1]));
        int prev = intervals[0][1];

        for(int i = 1; i < intervals.length; i++){
            if (prev > intervals[i][0]) {
                ans++;
            } else {
                prev = intervals[i][1];
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[][] intervals = { { 1, 2 },
                { 2, 3 },
                { 3, 4 },
                { 1, 3 } };

        System.out.println(eraseOverlapIntervals(intervals));
    }
}
