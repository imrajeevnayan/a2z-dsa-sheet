
class Solution {
    public List<Integer> topStudents(String[] positive_feedback,String[] negative_feedback, String[] report, int[] student_id, int k) {

        Set<String> pos = new HashSet<>(Arrays.asList(positive_feedback));
        Set<String> neg = new HashSet<>(Arrays.asList(negative_feedback));

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            new Comparator<int[]>() {
                public int compare(int[] a, int[] b) {
                    if (a[0] != b[0])
                        return Integer.compare(b[0], a[0]);
                    return Integer.compare(a[1], b[1]);
                }
            }
        );

        for (int i = 0; i < report.length; i++) {
            int score = 0;

            for (String word : report[i].split(" ")) {
                if (pos.contains(word)) score += 3;
                if (neg.contains(word)) score -= 1;
            }

            pq.offer(new int[]{score, student_id[i]});
        }

        List<Integer> ans = new ArrayList<>();

        while (k-- > 0) {
            ans.add(pq.poll()[1]);
        }

        return ans;
    }
}