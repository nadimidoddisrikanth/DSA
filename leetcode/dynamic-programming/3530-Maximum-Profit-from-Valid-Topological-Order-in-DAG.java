class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
       
        int[] p = new int[n];
        for (int[] e : edges) {
            p[e[1]] |= 1 << e[0];
        }

       
        int[] d = new int[1 << n];
        java.util.Arrays.fill(d, -1);
        d[0] = 0;

        for (int m = 0; m < 1 << n; m++) {
            if (d[m] < 0) {
                continue;         }

            int k = Integer.bitCount(m) + 1;

            for (int i = 0; i < n; i++) {
            
                if ((m >> i & 1) == 0 && (m & p[i]) == p[i]) {
                    int next = m | 1 << i;
                    d[next] = Math.max(d[next], d[m] + score[i] * k);
                }
            }
        }

       return  d[(1 << n) - 1];
    }
}