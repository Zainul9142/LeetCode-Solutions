class Solution {
    private static final int OFFSET = 1000;
    private String s1;
    private String s2;
    private boolean[][][] visited;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.visited = new boolean[s1.length() + 1][s2.length() + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        int n1 = s1.length();
        int n2 = s2.length();
        if (i == n1 && j == n2) {
            return diff == 0;
        }
        if (visited[i][j][diff + OFFSET]) {
            return false;
        }
        visited[i][j][diff + OFFSET] = true;

        if (i < n1 && Character.isDigit(s1.charAt(i)) && diff <= 0) {
            int num = 0;
            for (int p = i; p < n1 && Character.isDigit(s1.charAt(p)); p++) {
                num = num * 10 + (s1.charAt(p) - '0');
                if (dfs(p + 1, j, diff + num)) {
                    return true;
                }
            }
        } else if (j < n2 && Character.isDigit(s2.charAt(j)) && diff >= 0) {
            int num = 0;
            for (int p = j; p < n2 && Character.isDigit(s2.charAt(p)); p++) {
                num = num * 10 + (s2.charAt(p) - '0');
                if (dfs(i, p + 1, diff - num)) {
                    return true;
                }
            }
        } else if (diff > 0 && j < n2 && !Character.isDigit(s2.charAt(j))) {
            return dfs(i, j + 1, diff - 1);
        } else if (diff < 0 && i < n1 && !Character.isDigit(s1.charAt(i))) {
            return dfs(i + 1, j, diff + 1);
        } else if (diff == 0 && i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
            return dfs(i + 1, j + 1, 0);
        }
        return false;
    }
}
