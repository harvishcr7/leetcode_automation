import java.util.*;

class Solution {
    public int countPalindromicSubsequences(String s) {
        int n = s.length();
        long[][][] dp = new long[4][n][n];
        long MOD = 1000000007;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                for (int c = 0; c < 4; c++) {
                    char ch = (char) ('a' + c);
                    if (i == j) {
                        if (s.charAt(i) == ch) {
                            dp[c][i][j] = 1;
                        } else {
                            dp[c][i][j] = 0;
                        }
                    } else {
                        if (s.charAt(i) != ch) {
                            dp[c][i][j] = dp[c][i + 1][j];
                        } else if (s.charAt(j) != ch) {
                            dp[c][i][j] = dp[c][i][j - 1];
                        } else {
                            if (i + 1 > j - 1) {
                                dp[c][i][j] = 2;
                            } else {
                                long inner = 2;
                                for (int k = 0; k < 4; k++) {
                                    inner = (inner + dp[k][i + 1][j - 1]) % MOD;
                                }
                                dp[c][i][j] = inner;
                            }
                        }
                    }
                }
            }
        }

        long ans = 0;
        for (int c = 0; c < 4; c++) {
            ans = (ans + dp[c][0][n - 1]) % MOD;
        }
        return (int) ans;
    }
}