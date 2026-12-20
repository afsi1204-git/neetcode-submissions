class Solution {
    public int heightChecker(int[] heights) {
        int c = 0;
        int[] arr = heights.clone();
        Arrays.sort(heights);
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != heights[i]) {
                c++;
            }
        }
        return c;
    }
}