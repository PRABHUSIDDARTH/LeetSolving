class Solution {

    public int[] sortItems(int n, int m, int[] group,
                          List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        int groupCount = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        // Step 2: Initialize both graphs
        List<List<Integer>> itemAdj = new ArrayList<>();
        List<List<Integer>> groupAdj = new ArrayList<>();

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupCount];

        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }

        for (int i = 0; i < groupCount; i++) {
            groupAdj.add(new ArrayList<>());
        }

        // Step 3: Build both graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                // Item dependency: prev -> i
                itemAdj.get(prev).add(i);
                itemIndegree[i]++;

                // Group dependency
                if (group[prev] != group[i]) {
                    groupAdj.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Topologically sort both graphs
        List<Integer> itemOrder =
            topoSort(itemAdj, itemIndegree, n);

        List<Integer> groupOrder =
            topoSort(groupAdj, groupIndegree, groupCount);

        // Step 5: Check for cycles
        if (itemOrder.size() != n ||
            groupOrder.size() != groupCount) {
            return new int[0];
        }

        // Step 6: Group items in topological order
        Map<Integer, List<Integer>> groupedItems =
            new HashMap<>();

        for (int item : itemOrder) {
            groupedItems
                .computeIfAbsent(group[item],
                                 k -> new ArrayList<>())
                .add(item);
        }

        // Step 7: Build final result using group order
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            if (groupedItems.containsKey(g)) {
                for (int item : groupedItems.get(g)) {
                    result[index++] = item;
                }
            }
        }

        return result;
    }

    // Reusable Kahn's Algorithm
    private List<Integer> topoSort(
            List<List<Integer>> adj,
            int[] indegree, int n) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        while (!q.isEmpty()) {
            int node = q.poll();

            result.add(node);

            for (int neighbour : adj.get(node)) {
                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }

        return result;
    }
}
