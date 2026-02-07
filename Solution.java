class Solution {
    int maxProduct(int[] arr) {
        int maxEnding = arr[0];
        int minEnding = arr[0];
        int ans = arr[0];

        for (int i = 1; i < arr.length; i++) {
            int x = arr[i];

            if (x < 0) {
                int temp = maxEnding;
                maxEnding = minEnding;
                minEnding = temp;
            }

            maxEnding = Math.max(x, maxEnding * x);
            minEnding = Math.min(x, minEnding * x);

            ans = Math.max(ans, maxEnding);
        }

        return ans;
    }
}
