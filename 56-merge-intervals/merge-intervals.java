class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals,
            (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> result = new ArrayList<>();

        int[] current = intervals[0];

        for (int i = 1; i < intervals.length; i++) {

            int[] next = intervals[i];

            // 1. What condition checks overlapping?
            if (current[1]>=next[0]) {
                
                // 2. Update current interval's end
                current[1] = Math.max(current[1],next[1]);
            } else {

                // 3. Save current interval
                // And make next the new current interval
                result.add(current);
                current = next;
            }
        }

        // Save the last remaining interval
        result.add(current);

        return result.toArray(new int[result.size()][]);
    }
}