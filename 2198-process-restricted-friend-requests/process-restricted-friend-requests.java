class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int ru = find(parent, u);
            int rv = find(parent, v);

            boolean canMerge = true;

            if (ru != rv) {
                for (int[] restriction : restrictions) {
                    int rx = find(parent, restriction[0]);
                    int ry = find(parent, restriction[1]);

                    if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                        canMerge = false;
                        break;
                    }
                }

                if (canMerge) {
                    parent[ru] = rv;
                }
            }

            result[i] = canMerge;
        }

        return result;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}