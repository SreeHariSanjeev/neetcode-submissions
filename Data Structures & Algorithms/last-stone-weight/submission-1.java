class Solution {
    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> heap = new PriorityQueue<Integer>((a,b) -> b-a);
        for(int stone : stones)
        {
            heap.add(stone);
        }

        while(heap.size() > 1)
        {
            int first = heap.poll();
            int second = heap.poll();
            if(first > second)
            {
                int remaining = first-second;
                heap.add(remaining);
            }
        }
        return heap.size() == 0? 0 : heap.peek();
    }
}
