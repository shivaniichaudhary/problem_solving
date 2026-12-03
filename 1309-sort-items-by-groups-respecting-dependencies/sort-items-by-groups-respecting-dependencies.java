
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Give every ungrouped item a unique group
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++)
            itemGraph.add(new ArrayList<>());

        for (int i = 0; i < m; i++)
            groupGraph.add(new ArrayList<>());

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Store items belonging to each group
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++)
            groupItems.add(new ArrayList<>());

        for (int i = 0; i < n; i++)
            groupItems.get(group[i]).add(i);

        // Build dependency graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort of groups
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree, m);

        if (sortedGroups.size() != m)
            return new int[0];

        List<Integer> ans = new ArrayList<>();

        // Topological sort of items inside each group
        for (int g : sortedGroups) {

            List<Integer> items = groupItems.get(g);

            List<Integer> sortedItems =
                topoSortItems(items, itemGraph, itemIndegree);

            if (sortedItems.size() != items.size())
                return new int[0];

            ans.addAll(sortedItems);
        }

        // Convert ArrayList to int[]
        int[] result = new int[n];

        for (int i = 0; i < n; i++)
            result[i] = ans.get(i);

        return result;
    }

    // Topological sort for groups
    List<Integer> topoSort(List<List<Integer>> graph,
                           int[] indegree, int size) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {

            int node = q.poll();
            result.add(node);

            for (int next : graph.get(node)) {

                indegree[next]--;

                if (indegree[next] == 0)
                    q.offer(next);
            }
        }

        return result;
    }

    // Topological sort for items within one group
    List<Integer> topoSortItems(List<Integer> items,
                                List<List<Integer>> graph,
                                int[] indegree) {

        Queue<Integer> q = new LinkedList<>();

        for (int item : items) {
            if (indegree[item] == 0)
                q.offer(item);
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {

            int node = q.poll();
            result.add(node);

            for (int next : graph.get(node)) {

                indegree[next]--;

                if (indegree[next] == 0)
                    q.offer(next);
            }
        }

        return result;
    }
}
