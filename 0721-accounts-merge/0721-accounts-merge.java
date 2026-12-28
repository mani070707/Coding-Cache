class DisjointSet {
    int[] size;
    int[] parent;

    DisjointSet(int n) {
        size = new int[n];
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    int findUPar(int node) {
        if (node == parent[node]) {
            return node;
        }
        return parent[node] = findUPar(parent[node]);
    }

    void unionBySize(int u, int v) {
        int ult_u = findUPar(u);
        int ult_v = findUPar(v);
        if (ult_u == ult_v) return;

        if (size[ult_u] < size[ult_v]) {
            parent[ult_u] = ult_v;
            size[ult_v] += size[ult_u];
        } else {
            parent[ult_v] = ult_u;
            size[ult_u] += size[ult_v];
        }
    }
}

class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        DisjointSet ds = new DisjointSet(n);
        Map<String, Integer> owner = new HashMap<>();

        // Step 1: common email wale accounts ko union karo
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < accounts.get(i).size(); j++) {
                String email = accounts.get(i).get(j);
                if (owner.containsKey(email)) {
                    ds.unionBySize(i, owner.get(email));
                } else {
                    owner.put(email, i);
                }
            }
        }

        // Step 2: emails ko ultimate parent ke hisaab se group karo
        Map<Integer, List<String>> groups = new HashMap<>();
        for (Map.Entry<String, Integer> e : owner.entrySet()) {
            int root = ds.findUPar(e.getValue());
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(e.getKey());
        }

        // Step 3: sort karo aur aage naam lagao
        List<List<String>> result = new ArrayList<>();
        for (Map.Entry<Integer, List<String>> g : groups.entrySet()) {
            List<String> emails = g.getValue();
            Collections.sort(emails);
            emails.add(0, accounts.get(g.getKey()).get(0));
            result.add(emails);
        }
        return result;
    }
}