class RabinKarp {
    // Computes hash and compares for pattern matching
    public static void search(String text, String pattern, int prime) {
        int n = text.length();
        int m = pattern.length();
        int pHash = 0, tHash = 0, h = 1, d = 256;

        for (int i = 0; i < m - 1; i++) h = (h * d) % prime;
        for (int i = 0; i < m; i++) {
            pHash = (d * pHash + pattern.charAt(i)) % prime;
            tHash = (d * tHash + text.charAt(i)) % prime;
        }

        for (int i = 0; i <= n - m; i++) {
            if (pHash == tHash) {
                if (text.substring(i, i + m).equals(pattern))
                    System.out.println("Pattern found at index " + i);
            }
            if (i < n - m) {
                tHash = (d * (tHash - text.charAt(i) * h) + text.charAt(i + m)) % prime;
                if (tHash < 0) tHash += prime;
            }
        }
    }
    public static void main(String[] args) {
        search("GEEKS FOR GEEKS", "GEEK", 101);
    }
}
