class Solution {
    public int minimumBuckets(String h) {
        int count = 0;
        int n = h.length();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            if (h.charAt(i) == 'H') {
                a[i] = 1;
                count++;
            }
        }

        int fcount = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] == 1) {

                if (i > 0 && a[i - 1] == 2) {
                    count--;
                    continue;
                }

                if (i + 1 < n && a[i + 1] == 0) {
                    a[i + 1] = 2;
                    fcount++;
                    count--;
                } 
                else if (i > 0 && a[i - 1] == 0) {
                    a[i - 1] = 2;
                    fcount++;
                    count--;
                }
            }
        }

        return count == 0 ? fcount : -1;
    }
}