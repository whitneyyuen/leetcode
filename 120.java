class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n];

        for (int i = 0; i < n; i++)
            dp[i] = triangle.get(n - 1).get(i);

        for (int i = triangle.size() - 2; i >= 0; i--) {
            int[] new_dp = new int[i+1];
            for (int j = 0; j < triangle.get(i).size(); j++) {
                new_dp[j] = triangle.get(i).get(j) + Math.min(dp[j], dp[j + 1]);
            }
            dp = new_dp;
        }
        return dp[0];
    }
}