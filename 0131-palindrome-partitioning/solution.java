class Solution {
    public List<List<String>> partition(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n][n];

        // Precompute all palindrome substrings in O(n^2) time
        for (int end = 0; end < n; end++) {
            for (int start = 0; start <= end; start++) {
                if (s.charAt(start) == s.charAt(end) && (end - start <= 2 || dp[start + 1][end - 1])) {
                    dp[start][end] = true;
                }
            }
        }

        List<List<String>> out = new ArrayList<>();
        helper(out, 0, 0, s, new ArrayList<>(), dp);
        return out;
    }

    private void helper(List<List<String>> out, int start, int end, String s, List<String> curr, boolean[][] dp) {
        if (start == s.length()) {
            out.add(new ArrayList<>(curr));
            return;
        }

        // Choice 1: Cut here if s[start...end] is a palindrome (O(1) lookup)
        if (dp[start][end]) {
            curr.add(s.substring(start, end + 1));
            helper(out, end + 1, end + 1, s, curr, dp);
            curr.remove(curr.size() - 1);
        }

        // Choice 2: Extend substring only if more characters remain
        if (end + 1 < s.length()) {
            helper(out, start, end + 1, s, curr, dp);
        }
    }
}
