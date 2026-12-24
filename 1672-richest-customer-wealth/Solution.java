class Solution {
    public int maximumWealth(int[][] accounts) {
        int max = 0;
        for (int[] customer : accounts) {   // one customer at a time
            int sum = 0;
            for (int money : customer) {    // add their bank balances
                sum += money;
            }
            max = Math.max(max, sum);       // keep the larger total
        }
        return max;
    }
}
