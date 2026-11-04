class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i : nums1) {
            list.add(i);
        }

        for (int j : nums2) {
            list.add(j);
        }

        Collections.sort(list);
        int left = 0;
        int right = list.size() - 1;

        int mid = (left + right) / 2;

        if (list.size() % 2 != 0) {
            return list.get(mid);
        }

        return ((list.get(mid) + list.get(mid + 1)) / 2.0);
    }
}
