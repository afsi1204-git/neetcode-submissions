class Solution {
    public int maxDifference(String s) {
        int[] freq = new int[100];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int odd = 0;
        int even = Integer.MAX_VALUE;

        for (int n : freq) {
            if (n % 2 !=0) {
                odd = Math.max(odd, n);
            } else if (n > 0) {
                even = Math.min(even, n);
            }
        }

        return odd - even;
    }
}