import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> indeg = new HashMap<>();
        Map<Integer, Integer> outdeg = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            outdeg.merge(u, 1, Integer::sum);
            indeg.merge(v, 1, Integer::sum);
        }

        int start = pairs[0][0];
        for (int node : outdeg.keySet()) {
            if (outdeg.getOrDefault(node, 0) > indeg.getOrDefault(node, 0)) {
                start = node;
                break;
            }
        }

        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int u = stack.peek();
            Deque<Integer> next = adj.get(u);

            if (next != null && !next.isEmpty()) {
                stack.push(next.pollLast());
            } else {
                path.add(stack.pop());
            }
        }

        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}