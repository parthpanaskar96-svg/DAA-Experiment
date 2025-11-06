import java.util.Arrays;

class Item {
    int value, weight;
    Item(int v, int w) { value = v; weight = w; }
}

public class FractionalKnapsack {
    public static double getMaxValue(Item[] items, int capacity) {
        Arrays.sort(items, (a, b) -> Double.compare((double)b.value / b.weight, (double)a.value / a.weight));
        double totalValue = 0;
        for (Item item : items) {
            if (capacity == 0) break;
            int taken = Math.min(item.weight, capacity);
            totalValue += taken * ((double)item.value / item.weight);
            capacity -= taken;
        }
        return totalValue;
    }

    public static void main(String[] args) {
        Item[] items = { new Item(100,20), new Item(200,30), new Item(120,30) };
        int capacity = 500;
        System.out.println("Max value: " + getMaxValue(items, capacity));
    }
}
