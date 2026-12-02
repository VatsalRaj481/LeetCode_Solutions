
class Solution {

    int[] parent;
    int[] rank;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    public void union(int a, int b) {

        int pa = find(a);
        int pb = find(b);

        if (pa == pb) return;

        if (rank[pa] < rank[pb]) {
            parent[pa] = pb;
        }
        else if (rank[pa] > rank[pb]) {
            parent[pb] = pa;
        }
        else {
            parent[pb] = pa;
            rank[pa]++;
        }
    }

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();

        // 1. Initialize DSU
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // 2. Build connected components
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // 3. Group characters by root
        Map<Integer, PriorityQueue<Character>> map =
            new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        // 4. Construct smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            result.append(map.get(root).poll());
        }

        return result.toString();
    }
}
