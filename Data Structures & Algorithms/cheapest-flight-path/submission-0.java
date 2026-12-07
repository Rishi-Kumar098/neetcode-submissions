
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] prices = new int[n];
        Arrays.fill(prices, Integer.MAX_VALUE);
        prices[src] = 0;

        // k stops means at most k + 1 flights
        for (int i = 0; i <= k; i++) {
            int[] temp = Arrays.copyOf(prices, n);
            boolean updated = false;

            for (int[] flight : flights) {
                int from = flight[0];
                int to = flight[1];
                int price = flight[2];

                if (prices[from] != Integer.MAX_VALUE && prices[from] + price < temp[to]) {
                    temp[to] = prices[from] + price;
                    updated = true;
                }
            }

            prices = temp;
            if (!updated) break;
        }

        return prices[dst] == Integer.MAX_VALUE ? -1 : prices[dst];
    }
}
