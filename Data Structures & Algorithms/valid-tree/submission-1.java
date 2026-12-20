//No loop
//

class Solution {
    public boolean validTree(int n, int[][] edges) {

        boolean [] visited = new boolean[n];
        Queue<int[]> queue = new LinkedList<>();
        Map<Integer, List<Integer>> adjacency = new HashMap<>();
        for(int[] edge : edges)
        {
            adjacency.putIfAbsent(edge[0], new ArrayList<>());
            adjacency.putIfAbsent(edge[1], new ArrayList<>());
            adjacency.get(edge[0]).add(edge[1]);
            adjacency.get(edge[1]).add(edge[0]);
        }

        int covered = 0;
        queue.add(new int[]{0, -1});
        while(!queue.isEmpty())
        {
            int[] item = queue.poll();
            int node = item[0];
            int parent = item[1];
            covered++;
          
            visited[node] = true;
            List<Integer> neigh = adjacency.get(node);
            if(neigh == null)
                continue;
            for(Integer x : neigh)
            {
                if(x == parent)
                {
                    continue;
                }
                if(visited[x] == true)
                {
                    return false; //cycle
                }
                queue.add(new int[]{x, node});
            }
        }
        return covered == n;
    }
}
