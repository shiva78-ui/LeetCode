import java.util.*;

class Solution {

    public int[][] merge(int[][] intervals) {

        // Step 1: Sort intervals by starting point
        Arrays.sort(intervals,
            (a, b) -> Integer.compare(a[0], b[0]));

        // Step 2: Create ArrayList to store merged intervals
        ArrayList<int[]> ans = new ArrayList<>();

        // Step 3: Traverse all intervals
        for (int i = 0; i < intervals.length; i++) {

            // Extract starting and ending points
            int start = intervals[i][0];
            int end = intervals[i][1];

            // Step 4: Check whether intervals overlap
            if (!ans.isEmpty() &&
                start <= ans.get(ans.size() - 1)[1]) {

                // Merge overlapping intervals
                ans.get(ans.size() - 1)[1] =
                    Math.max(ans.get(ans.size() - 1)[1], end);

            } else {

                // Add a new interval if no overlap
                ans.add(new int[]{start, end});
            }
        }

        // Step 5: Convert ArrayList into 2D array
        return ans.toArray(new int[ans.size()][]);
    }
}