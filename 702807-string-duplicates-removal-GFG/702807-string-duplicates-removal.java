class Solution {
    public String removeDuplicates(String str) {
        StringBuilder sb = new StringBuilder();
        boolean[] map = new boolean[256];

        remDup(str, 0, sb, map);

        return sb.toString();
    }

    public void remDup(String str, int index,
                       StringBuilder sb, boolean[] map) {
        // base case
        if (index == str.length()) {
            return;
        }

        char current = str.charAt(index);

        if (map[current]) {
            remDup(str, index + 1, sb, map);
        } else {
            map[current] = true;
            remDup(str, index + 1, sb.append(current), map);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna