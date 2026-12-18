import java.util.*;
import java.math.BigInteger;

class Solution {

    static class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long eval(long x) {
            return m * x + b;
        }
    }

    private boolean isBad(Line a, Line b, Line c) {
        BigInteger left = BigInteger.valueOf(b.b - a.b)
                .multiply(BigInteger.valueOf(b.m - c.m));

        BigInteger right = BigInteger.valueOf(c.b - b.b)
                .multiply(BigInteger.valueOf(a.m - b.m));

        return left.compareTo(right) >= 0;
    }

    private void addLine(Deque<Line> hull, Line line) {
        while (hull.size() >= 2) {
            Line last = hull.removeLast();
            Line secondLast = hull.peekLast();

            if (isBad(secondLast, last, line)) {
                continue;
            }

            hull.addLast(last);
            break;
        }

        hull.addLast(line);
    }

    private long query(Deque<Line> hull, long x) {
        while (hull.size() >= 2 &&
               hull.peekFirst().eval(x) >=
               hull.toArray(new Line[0])[1].eval(x)) {
            hull.removeFirst();
        }

        return hull.peekFirst().eval(x);
    }

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] sumNums = new long[n + 1];
        long[] sumCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            sumNums[i + 1] = sumNums[i] + nums[i];
            sumCost[i + 1] = sumCost[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;
        long[] prev = new long[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int q = 1; q <= n; q++) {
            long[] curr = new long[n + 1];
            Arrays.fill(curr, INF);

            Deque<Line> hull = new ArrayDeque<>();

            for (int r = q; r <= n; r++) {
                int l = r - 1;

                if (prev[l] != INF) {
                    addLine(hull,
                            new Line(-sumCost[l], prev[l]));
                }

                long x = sumNums[r] + (long) k * q;

                long best = query(hull, x);
                curr[r] = x * sumCost[r] + best;
            }

            answer = Math.min(answer, curr[n]);
            prev = curr;
        }

        return answer;
    }
}