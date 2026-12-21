class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n1, n2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        // diff ranges from -1000 to +1000, offset by 1000 to avoid negative indices
        this.memo = new Boolean[n1 + 1][n2 + 1][2005];
        
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        // Base case: both strings reached the end with 0 net character difference
        if (i == n1 && j == n2) {
            return diff == 0;
        }
        
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: s1[i] is a digit -> try all possible numeric splits (1 to 3 digits)
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n1 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 2: s2[j] is a digit -> try all possible numeric splits (1 to 3 digits)
        if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n2 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 3: Neither is a digit (or at end of string). Resolve the wildcard diff:
        if (diff > 0) {
            // s1 has extra wildcard characters; consume one letter from s2
            if (j < n2 && dfs(i, j + 1, diff - 1)) {
                return memo[i][j][diff + 1000] = true;
            }
        } else if (diff < 0) {
            // s2 has extra wildcard characters; consume one letter from s1
            if (i < n1 && dfs(i + 1, j, diff + 1)) {
                return memo[i][j][diff + 1000] = true;
            }
        } else {
            // diff == 0: Both must have matching lowercase letters
            if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                if (dfs(i + 1, j + 1, 0)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
        }

        return memo[i][j][diff + 1000] = false;
    }
}
