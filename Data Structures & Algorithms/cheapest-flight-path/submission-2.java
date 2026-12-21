class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        Map<Integer, List<Edge>> adjacencyMap = new HashMap<>();
        int[] costFor = new int[n];
        for(int i = 0; i<n; i++)
        {
            adjacencyMap.putIfAbsent(i, new ArrayList<>());
            costFor[i] = Integer.MAX_VALUE;
        }
        for(int i = 0; i<flights.length; i++)
        {
            int sr = flights[i][0];
            int ds = flights[i][1];
            List<Edge> list = adjacencyMap.get(sr);
            list.add(new Edge(ds, flights[i][2]));
        }

        costFor[src] = 0;
        Queue<Edge> queue = new LinkedList<>();
        queue.add(new Edge(src, 0));
        int stops = 0;
        while(!queue.isEmpty())
        {
            int size = queue.size();
      
            for(int i = 0; i<size; i++)
            {
                Edge item = queue.poll();
                int node = item.node;
                int cosForParent = item.cost;
                for(Edge adj : adjacencyMap.get(node))
                {
                    int child = adj.node;
                    int toReachCost = adj.cost;
                    int totalCost = cosForParent+toReachCost;
                    if(totalCost <= costFor[child])
                    {
                        queue.add(new Edge(child, totalCost));
                        costFor[child] = totalCost;
                    }
                }
            }
            stops++;
            if(stops > k)
            {
                break;
            }
        }
        if(costFor[dst] == Integer.MAX_VALUE)
        {
            return -1;
        }
        return costFor[dst];

    }
    
    class Edge
    {
        int node;
        int cost;
        Edge(int node, int cost)
        {
            this.node = node;
            this.cost = cost;
        }
    }
}
