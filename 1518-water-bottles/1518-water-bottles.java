class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
       
        int c = numBottles;
        while (numBottles >= numExchange) {
            int a = numBottles / numExchange;
            int r = numBottles % numExchange;

            numBottles = a+r;
            c += a;
        }
        return c;
    }
}