class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int a = 0, b = 0;

        for (int j = 0; j < t.length() && b < n; j++) {
            char c = t.charAt(j);

            if (s.charAt(b) == c) b++;     // normal match
            b = Math.max(b, a + 1);        // spend wildcard (uses OLD a)

            if (s.charAt(a) == c) a++;     // clean match
        }
        return b == n;
    }
}