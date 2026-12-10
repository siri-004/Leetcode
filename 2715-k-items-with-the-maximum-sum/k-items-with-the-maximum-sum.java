class Solution {
    public int kItemsWithMaximumSum(int numOnes, int numZeros, int numNegOnes, int k) {
        if(numOnes>=k) return k;
        int left=k-numOnes;
        if(numZeros>=left) return numOnes;
        left-=numZeros;
        return numOnes-left;
    }
}