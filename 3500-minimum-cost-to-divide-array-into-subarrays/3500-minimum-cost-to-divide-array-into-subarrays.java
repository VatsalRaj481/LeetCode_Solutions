class Solution {

    static class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long query(long x) {
            return m * x + b;
        }
    }

    static class ConvexHull {
        Deque<Line> hull = new ArrayDeque<>();

        boolean bad(Line l1, Line l2, Line l3) {
            return (l3.b - l1.b) * (l1.m - l2.m)
                 <= (l2.b - l1.b) * (l1.m - l3.m);
        }

        void add(Line line) {
            while (hull.size() >= 2) {
                Line l3 = line;
                Line l2 = hull.removeLast();
                Line l1 = hull.peekLast();

                if (bad(l1, l2, l3)) {
                    continue;
                }

                hull.addLast(l2);
                break;
            }

            hull.addLast(line);
        }

        long query(long x) {
            while (hull.size() >= 2 &&
                   hull.peekFirst().query(x) >=
                   hull.stream().skip(1).findFirst().get().query(x)) {
                hull.removeFirst();
            }

            return hull.peekFirst().query(x);
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] P = new long[n + 1];
        long[] C = new long[n + 1];

        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int groups = 1; groups <= n; groups++) {

            long[] curr = new long[n + 1];
            Arrays.fill(curr, INF);

            ConvexHull cht = new ConvexHull();

            for (int j = groups; j <= n; j++) {

                int p = j - 1;

                if (prev[p] != INF) {
                    cht.add(new Line(-C[p], prev[p]));
                }

                long x = P[j] + (long) k * groups;

                curr[j] = P[j] * C[j]
                        + (long) k * groups * C[j]
                        + cht.query(x);
            }

            prev = curr;
            answer = Math.min(answer, prev[n]);
        }

        return answer;
    }
}