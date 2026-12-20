class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adjacents = new ArrayList<>();
        for(int i = 0;i<n; i++){
            adjacents.add(i, new ArrayList<>());
        }

        for(int i = 0;i<edges.length; i++){
            adjacents.get(edges[i][0]).add(edges[i][1]);
            adjacents.get(edges[i][1]).add(edges[i][0]);
        }

        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        
        int components = 0;
        for(int i = 0; i<n; i++)
        {
            if(visited[i] == false)
            {
                queue.add(i);
                components++;
            }

            while(!queue.isEmpty())
            {
                Integer item = queue.poll();
                visited[item] = true;
                List<Integer> list = adjacents.get(item);
                for(Integer val : list)
                {
                    if(visited[val] == false)
                        queue.add(val);
                }
            }
           
        }
        return components;
       
    }
}
