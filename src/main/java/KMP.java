import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class KMP {
    public static int[] buildLPS(String pat) {
        int m = pat.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;
        while (i < m) {
            if (pat.charAt(i) == pat.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    public static List<Integer> search(String txt, String pat) {
        List<Integer> res = new ArrayList<>();
        int n = txt.length();
        int m = pat.length();
        if (m == 0) {
            for (int i = 0; i <= n; i++) res.add(i);
            return res;
        }
        int[] lps = buildLPS(pat);
        int i = 0;
        int j = 0;
        while (i < n) {
            if (txt.charAt(i) == pat.charAt(j)) {
                i++;
                j++;
                if (j == m) {
                    res.add(i - j);
                    j = lps[j - 1];
                }
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        return res;
    }

    public static void runTest(String text, String pattern) {
        long t0 = System.nanoTime();
        List<Integer> matches = search(text, pattern);
        long t1 = System.nanoTime();
        System.out.println("pattern: \"" + pattern + "\"");
        System.out.println("text length: " + text.length());
        System.out.println("pattern length: " + pattern.length());
        System.out.println("matches count: " + matches.size());
        System.out.println("match positions: " + matches);
        System.out.println("time (ns): " + (t1 - t0));
        System.out.println("-----------------------------");
    }

    public static void main(String[] args) {
        String shortText = "abababababa";
        String shortPattern = "aba";
        runTest(shortText, shortPattern);

        String mediumText = "thequickbrownfoxjumpsoverthelazydogthequickbrownfoxjumpsoverthelazydog";
        String mediumPattern = "thequick";
        runTest(mediumText, mediumPattern);

        int longN = 200000;
        StringBuilder sb = new StringBuilder(longN);
        Random rnd = new Random(42);
        char[] letters = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        for (int i = 0; i < longN; i++) {
            sb.append(letters[rnd.nextInt(letters.length)]);
        }
        String longText = sb.toString();
        String longPattern = "qwerty";
        int injectPos1 = 5000;
        int injectPos2 = 100000;
        if (injectPos1 + longPattern.length() < longText.length()) {
            StringBuilder t = new StringBuilder(longText);
            t.replace(injectPos1, injectPos1 + longPattern.length(), longPattern);
            t.replace(injectPos2, injectPos2 + longPattern.length(), longPattern);
            longText = t.toString();
        }
        runTest(longText, longPattern);
    }
}
