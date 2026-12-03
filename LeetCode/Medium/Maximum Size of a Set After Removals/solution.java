class Solution {
    public int maximumSetSize(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int limit = n / 2;

        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for (int num : nums1) set1.add(num);
        
        for (int num : nums2)  set2.add(num);
        

        Set<Integer> only1 = new HashSet<>(set1);
        only1.removeAll(set2);

        Set<Integer> only2 = new HashSet<>(set2);
        only2.removeAll(set1);

        Set<Integer> common = new HashSet<>(set1);
        common.retainAll(set2);

        int pick1 = Math.min(only1.size(), limit);
        int pick2 = Math.min(only2.size(), limit);

        int rem1 = limit - pick1;
        int rem2 = limit - pick2;

        int usedCommon = Math.min(common.size(), rem1 + rem2);

        return pick1 + pick2 + usedCommon;
    }
}