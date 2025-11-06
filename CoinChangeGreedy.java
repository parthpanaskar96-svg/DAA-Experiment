import java.util.Arrays;

public class CoinChangeGreedy {
    // Function to find the minimum number of coins
    public static void greedyCoinChange(int[] coins, int amount) {
        // Sort coins in descending order
        Arrays.sort(coins);
        int n = coins.length;
        
        int remainingAmount = amount;
        int[] count = new int[n]; // To count coins used
        
        for (int i = n - 1; i >= 0; i--) {
            // Use as many coins of coins[i] as possible
            while (coins[i] <= remainingAmount) {
                remainingAmount -= coins[i];
                count[i]++;
            }
        }
        
        if (remainingAmount != 0) {
            System.out.println("Amount cannot be formed with given coins.");
        } else {
            System.out.println("Coins used to form amount " + amount + ":");
            for (int i = n - 1; i >= 0; i--) {
                if (count[i] > 0) {
                    System.out.println(coins[i] + " : " + count[i]);
                }
            }
        }
    }
    
    public static void main(String[] args) {
        int[] coins = {1,2, 5, 10, 25};
        int amount = 63;
        greedyCoinChange(coins, amount);
    }
}
