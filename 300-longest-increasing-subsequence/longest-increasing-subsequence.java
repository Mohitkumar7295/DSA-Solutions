class Solution {
    public int lengthOfLIS(int[] nums) {
       List<Integer> tails = new ArrayList<>();

        for (int x : nums) {
            int idx = lowerBound(tails, x);
            if (idx == tails.size()) {
                tails.add(x);
            } else {
                tails.set(idx, x);
            }
        }

        return tails.size();
    }
    private int lowerBound(List<Integer> arr, int target) {
        int left = 0;
        int right = arr.size();

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }
}