class Solution {
    public int[] sortItems(int n, int m, int[] group,List<List<Integer>>beforeItems) {
        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        // Step 2: Create graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }
        // Step 3: Build graphs
        for (int i = 0; i < n; i++) {
            for (int j : beforeItems.get(i)) {
                if (group[i] == group[j]) {
                    itemGraph.get(j).add(i);
                } else {
                    groupGraph.get(group[j]).add(group[i]);
                }
            }
        }
        // Step 4: Topological sort both graphs
        List<Integer> groupOrder = topoSort(groupGraph, m);
        List<Integer> itemOrder = topoSort(itemGraph, n);
        if (groupOrder.size() != m ||
                itemOrder.size() != n) {
            return new int[0];
        }
        // Step 5: Group items according to item order
        List<List<Integer>> orderedGroups = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            orderedGroups.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            orderedGroups.get(group[item]).add(item);
        }
        // Step 6: Combine groups according to group order
        int[] result = new int[n];
        int index = 0;
        for (int g : groupOrder) {
            for (int item : orderedGroups.get(g)) {
                result[index++] = item;
            }
        }
        return result;
    }
    private List<Integer> topoSort(
            List<List<Integer>> graph, int size) {
        int[] indegree = new int[size];
        // Calculate indegrees
        for (int i = 0; i < size; i++) {
            for (int neighbor : graph.get(i)) {
                indegree[neighbor]++;
            }
        }
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int neighbor : graph.get(node)) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }
        return order;
    }
}