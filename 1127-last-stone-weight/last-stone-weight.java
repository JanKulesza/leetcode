class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int s : stones)
            pq.offer(s);
        int x;
        int y;
        while(pq.size() > 1) {
            x = pq.poll();
            y = pq.poll();
            if(x != y)
                pq.offer(Math.abs(y - x));
        }
        return pq.isEmpty() ? 0 : pq.poll();
    }
}