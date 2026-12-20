class KthLargest {

    PriorityQueue<Integer> heap = new PriorityQueue<>((a,b) -> a-b);
    int k = 0;
    public KthLargest(int k, int[] nums) {
        for(int i = 0; i<nums.length; i++)
        {
            heap.add(nums[i]);
            if(heap.size() > k)
            {
                heap.poll();
            }
        }
        this.k = k;
        System.out.println(heap.peek());
    }
    
    public int add(int val) {
        heap.add(val);
        if(heap.size() > k)
        {
            heap.poll();
        }
        return heap.peek();
    }
}
