class Solution {
    public int maxDifference(String s) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int odd = 0;
        int even = 100;

        for (int i = 0; i < 26; i++) {
            if (freq[i] % 2 != 0) {
                if (freq[i] > odd) {
                    odd = freq[i];
                }
            }
            else if (freq[i] > 0) {
                if (freq[i] < even) {
                    even = freq[i];
                }
            }
        }

        return odd - even;
    }
}