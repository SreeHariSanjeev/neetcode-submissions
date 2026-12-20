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

        
        boolean val = dfs(0, -1, visited, adjacency);
        if(val == false)
            return false;
        for(int i = 0; i<n; i++)
        {
            if(visited[i] == false)
                return false;
        }
        return true;
    
    }
    boolean dfs(int start, int parent , boolean [] visited, Map<Integer, List<Integer>> adjacency)
    {
        if(visited[start])
            return false;

        visited[start] = true;

        boolean val = true;
        List<Integer> list = adjacency.get(start);

        if(list == null)
            return true;
        for(int item : list)
        {
            if(item == parent)
                continue;
            val = val & dfs(item, start, visited, adjacency);
        }
        return val;
    }
}
