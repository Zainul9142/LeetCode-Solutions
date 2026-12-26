class Solution {
    public int minimumBuckets(String hamsters) {
        int buckets = 0;
        int n = hamsters.length();
        int lastBucket = -2;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                if (lastBucket == i - 1) {
                    continue;
                }
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    lastBucket = i + 1;
                    buckets++;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    lastBucket = i - 1;
                    buckets++;
                } else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}