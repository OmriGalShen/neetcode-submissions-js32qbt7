class Solution {
    private static class UnionFind {
        int[] parent;
        int[] size;

        public UnionFind(int n) {
            parent = new int[n];
            size = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        public int find(int v) {
            if (v != parent[v]) {
                parent[v] = find(parent[v]);
            }
            return parent[v];
        }

        public boolean union(int v, int u) {
            v = find(v);
            u = find(u);
            if (v == u) {
                return false;
            }
            if (size[v] < size[u]) {
                parent[v] = u;
                size[u] += size[v];
            } else {
                parent[u] = v;
                size[v] += size[u];
            }
            return true;
        }
    }
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        UnionFind uf = new UnionFind(n);
        Map<String, Integer> emailToAccount = new HashMap<>();
        for (int i = 0;i < n; i++) {
            List<String> account = accounts.get(i);
            for (int j = 1; j < account.size(); j++) {
                String email = account.get(j);
                if (emailToAccount.containsKey(email)) {
                    int baseAccount = emailToAccount.get(email);
                    uf.union(baseAccount, i);
                } else {
                    emailToAccount.put(email, i);
                }
            }
        }
        Map<Integer, List<String>> accountToEmails = new HashMap<>();
        for (String email : emailToAccount.keySet()) {
            int account = emailToAccount.get(email);
            account = uf.find(account);
            accountToEmails.computeIfAbsent(account, k -> new ArrayList<>()).add(email);
        }
        List<List<String>> result = new ArrayList<>();
        for (int account : accountToEmails.keySet()) {
            List<String> emails = accountToEmails.get(account);
            Collections.sort(emails);
            String name = accounts.get(account).get(0);
            List<String> entry = new ArrayList<>();
            entry.add(name);
            entry.addAll(emails);
            result.add(entry);
        }
        return result;
    }
}