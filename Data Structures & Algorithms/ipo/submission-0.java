class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        // Pair profits with their corresponding capital
        int[][] projects = new int[n][2];
        for (int i = 0; i < n; i++) {
            projects[i][0] = capital[i];
            projects[i][1] = profits[i];
        }
        
        // Sort projects by capital required
        Arrays.sort(projects, Comparator.comparingInt(a -> a[0]));
        
        // Max-heap for profits
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        
        int i = 0;
        // Iterate for k projects
        for (int j = 0; j < k; j++) {
            // Add all projects that can be started with current capital w
            while (i < n && projects[i][0] <= w) {
                maxHeap.offer(projects[i][1]);
                i++;
            }
            // If there are projects available, take the one with the maximum profit
            if (!maxHeap.isEmpty()) {
                w += maxHeap.poll(); // Add the maximum profit to current capital
            } else {
                break; // No more projects can be started
            }
        }
        
        return w; // Return the final capital
    }
}