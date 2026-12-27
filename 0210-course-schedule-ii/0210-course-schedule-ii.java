class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int V = numCourses;
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }

        Queue<Integer> q = new LinkedList<>();
        int[] Indegree = new int[V];
        int[] topo = new int[V];

        for(int[] pre : prerequisites){
            int course = pre[0];
            int preReq = pre[1];
            adj.get(preReq).add(course);
            Indegree[course]++;
        }

        for(int i=0;i<V;i++){
            if(Indegree[i] == 0){
                q.offer(i);
            }
        }

        int cnt = 0;
        
        while(!q.isEmpty()){
            int node = q.poll();
            topo[cnt++] = node;

            for(int it : adj.get(node)){
                Indegree[it]--;

                if(Indegree[it] == 0){
                    q.offer(it);
                }
            }
        }

        return cnt == V ? topo : new int[]{};

    }
}