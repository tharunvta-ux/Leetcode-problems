class Solution {
    public int minimumAverageDifference(int[] a) {
        long total = 0;
        for (int num : a) {
            total += num;
        }

        long leftSum = 0;
        long min = Long.MAX_VALUE;
        int idx = 0;

        for (int i = 0; i < a.length; i++) {
            leftSum += a[i];

            long avg1 = leftSum / (i + 1);
            long avg2 = 0;

            if (i != a.length - 1) {
                avg2 = (total - leftSum) / (a.length - i - 1);
            }

            long diff = Math.abs(avg1 - avg2);

            if (diff < min) {
                min = diff;
                idx = i;
            }
        }

        return idx;
    }
}