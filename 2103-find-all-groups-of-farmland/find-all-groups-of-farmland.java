import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int r2 = i;
                    int c2 = j;
                
                    while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                        c2++;
                    }
                    while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                        r2++;
                    }
                    result.add(new int[]{i, j, r2, c2});
                    for (int row = i; row <= r2; row++) {
                        for (int col = j; col <= c2; col++) {
                            land[row][col] = 0;
                        }
                    }
                }
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}
