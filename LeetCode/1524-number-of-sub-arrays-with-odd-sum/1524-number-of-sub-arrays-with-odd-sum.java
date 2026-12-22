
class Solution {
    public int numOfSubarrays(int[] arr) {

        int mod = 1000000007;

        int evenCount = 1;
        int oddCount = 0;

        int prefixSum = 0;
        int count = 0;

        for (int num : arr) {

            prefixSum += num;

            if (prefixSum % 2 == 0) {

                count = (count + oddCount) % mod;
                evenCount++;

            } else {

                count = (count + evenCount) % mod;
                oddCount++;
            }
        }

        return count;
    }
}
