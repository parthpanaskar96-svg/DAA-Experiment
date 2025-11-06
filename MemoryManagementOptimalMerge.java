import java.util.PriorityQueue;

public class MemoryManagementOptimalMerge {

    public static int optimalMergeCost(int[] blocks) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        // Add all free memory blocks to min-heap
        for (int block : blocks) {
            minHeap.add(block);
        }
        
        int totalCost = 0;
        
        // Merge blocks until one block remains
        while (minHeap.size() > 1) {
            int first = minHeap.poll();    // Smallest block
            int second = minHeap.poll();   // Next smallest block
            
            int merged = first + second;   // Merge blocks
            totalCost += merged;           // Add merge cost
            
            minHeap.add(merged);           // Add merged block back
        }
        return totalCost;
    }
    
    public static void main(String[] args) {
        int[] freeBlocks = {20, 30, 10, 5, 15};
        int cost = optimalMergeCost(freeBlocks);
        System.out.println("Minimum total merge cost for memory blocks: " + cost);
    }
}
