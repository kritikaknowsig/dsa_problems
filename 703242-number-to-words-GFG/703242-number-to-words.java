class Solution {
    String[] small = {
        "Zero", "One", "Two", "Three", "Four",
        "Five", "Six", "Seven", "Eight", "Nine",
        "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen",
        "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };

    String[] tens = {
        "", "", "Twenty", "Thirty", "Forty",
        "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };

    public String convertToWords(int n) {
        if (n == 0) return "Zero";
        return solve(n);
    }

    String solve(int n) {

        // Base case
        if (n == 0) return "";

        if (n < 20)
            return small[n];

        // Tens
        if (n < 100)
            return (tens[n / 10] + " " + solve(n % 10)).trim();

        // Hundreds
        if (n < 1000)
            return (solve(n / 100) + " Hundred " + solve(n % 100)).trim();

        // Thousands
        if (n < 1000000)
            return (solve(n / 1000) + " Thousand " + solve(n % 1000)).trim();

        // Millions
        if (n < 1000000000)
            return (solve(n / 1000000) + " Million " + solve(n % 1000000)).trim();

        // Billions
        return (solve(n / 1000000000) + " Billion " + solve(n % 1000000000)).trim();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna