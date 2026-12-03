import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] g = new int[n];
        int groupCount = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                g[i] = groupCount++;
            } else {
                g[i] = group[i];
            }
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[groupCount];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < groupCount; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndeg = new int[n];
        int[] groupIndeg = new int[groupCount];

        for (int i = 0; i < n; i++) {
            for (int pre : beforeItems.get(i)) {
                if (g[pre] == g[i]) {
                    itemGraph[pre].add(i);
                    itemIndeg[i]++;
                } else {
                    groupGraph[g[pre]].add(g[i]);
                    groupIndeg[g[i]]++;
                }
            }
        }

        int[] groupOrder = new int[groupCount];
        int idx = 0;
        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < groupCount; i++) {
            if (groupIndeg[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            groupOrder[idx++] = u;

            for (int v : groupGraph[u]) {
                if (--groupIndeg[v] == 0) {
                    q.offer(v);
                }
            }
        }

        if (idx != groupCount) {
            return new int[0];
        }

        List<Integer>[] groupItems = new ArrayList[groupCount];

        for (int i = 0; i < groupCount; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            groupItems[g[i]].add(i);
        }

        int[] res = new int[n];
        int pos = 0;

        for (int gid : groupOrder) {
            List<Integer> items = groupItems[gid];
            Queue<Integer> itemQueue = new ArrayDeque<>();

            for (int item : items) {
                if (itemIndeg[item] == 0) {
                    itemQueue.offer(item);
                }
            }

            int processed = 0;

            while (!itemQueue.isEmpty()) {
                int u = itemQueue.poll();
                res[pos++] = u;
                processed++;

                for (int v : itemGraph[u]) {
                    if (--itemIndeg[v] == 0) {
                        itemQueue.offer(v);
                    }
                }
            }

            if (processed != items.size()) {
                return new int[0];
            }
        }

        return res;
    }
}