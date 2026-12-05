class Solution {

    public double findMedianSortedArrays(int[] a, int[] b) {

        int n = a.length;
        int m = b.length;

        int[] c = new int[n + m];
        int i = 0, j = 0, k = 0;

        while (i < n && j < m) {
            if (a[i] <= b[j]) {
                c[k++] = a[i++];
            } else {
                c[k++] = b[j++];
            }
        }

        while (i < n) {
            c[k++] = a[i++];
        }

        while (j < m) {
            c[k++] = b[j++];
        }

        int len = n + m;

        if (len % 2 == 1)
            return c[len / 2];

        return (c[len / 2] + c[len / 2 - 1]) / 2.0;
    }
}