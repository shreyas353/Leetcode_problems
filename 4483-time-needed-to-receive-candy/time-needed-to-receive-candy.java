class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        return Math.min(numChildren/8,(numAdults+numChildren)/12)*5;
    }
}