package hypernym.common;

import java.util.Locale;

/**
 * Porter stemmer (M.F. Porter, 1980, with the author's later revisions).
 *
 * SHARED: both jobs must use this class. Two different stemmers would give
 * different words, and the join in Job 2 would silently lose pairs.
 */
public final class Stemmer {
    private static final String[][] STEP2 = {
        {"ational", "ate"}, {"tional", "tion"}, {"enci", "ence"}, {"anci", "ance"}, {"izer", "ize"},
        {"bli", "ble"}, {"alli", "al"}, {"entli", "ent"}, {"eli", "e"}, {"ousli", "ous"},
        {"ization", "ize"}, {"ation", "ate"}, {"ator", "ate"}, {"alism", "al"}, {"iveness", "ive"},
        {"fulness", "ful"}, {"ousness", "ous"}, {"aliti", "al"}, {"iviti", "ive"}, {"biliti", "ble"},
        {"logi", "log"}};
    private static final String[][] STEP3 = {
        {"icate", "ic"}, {"ative", ""}, {"alize", "al"}, {"iciti", "ic"}, {"ical", "ic"},
        {"ful", ""}, {"ness", ""}};
    private static final String[] STEP4 = {
        "al", "ance", "ence", "er", "ic", "able", "ible", "ant", "ement", "ment", "ent",
        "ion", "ou", "ism", "ate", "iti", "ous", "ive", "ize"};

    private Stemmer() { }

    /** Lower-cases and stems one word. */
    public static String stem(String word) {
        String w = word.toLowerCase(Locale.ROOT);
        if (w.length() <= 2) {
            return w;
        }
        w = step1a(w);
        w = step1b(w);
        if (w.endsWith("y") && hasVowel(cut(w, 1))) {
            w = cut(w, 1) + "i";
        }
        w = replaceSuffix(w, STEP2);
        w = replaceSuffix(w, STEP3);
        w = step4(w);
        return step5(w);
    }

    private static String step1a(String w) {
        if (w.endsWith("sses") || w.endsWith("ies")) {
            return cut(w, 2);
        }
        return w.endsWith("s") && !w.endsWith("ss") ? cut(w, 1) : w;
    }

    private static String step1b(String w) {
        if (w.endsWith("eed")) {
            return measure(cut(w, 3)) > 0 ? cut(w, 1) : w;
        }
        String s;
        if (w.endsWith("ed") && hasVowel(cut(w, 2))) {
            s = cut(w, 2);
        } else if (w.endsWith("ing") && hasVowel(cut(w, 3))) {
            s = cut(w, 3);
        } else {
            return w;
        }
        if (s.endsWith("at") || s.endsWith("bl") || s.endsWith("iz")) {
            return s + "e";
        }
        if (doubleConsonant(s)) {
            char c = s.charAt(s.length() - 1);
            return c == 'l' || c == 's' || c == 'z' ? s : cut(s, 1);
        }
        return measure(s) == 1 && endsCvc(s) ? s + "e" : s;
    }

    /** Only the longest matching suffix counts, even if its condition then fails. */
    private static String replaceSuffix(String w, String[][] rules) {
        String[] best = null;
        for (String[] r : rules) {
            if (w.endsWith(r[0]) && (best == null || r[0].length() > best[0].length())) {
                best = r;
            }
        }
        if (best == null) {
            return w;
        }
        String s = cut(w, best[0].length());
        return measure(s) > 0 ? s + best[1] : w;
    }

    private static String step4(String w) {
        String best = null;
        for (String r : STEP4) {
            if (w.endsWith(r) && (best == null || r.length() > best.length())) {
                best = r;
            }
        }
        if (best == null) {
            return w;
        }
        String s = cut(w, best.length());
        if (best.equals("ion") && !s.endsWith("s") && !s.endsWith("t")) {
            return w;
        }
        return measure(s) > 1 ? s : w;
    }

    private static String step5(String w) {
        if (w.endsWith("e")) {
            String s = cut(w, 1);
            int m = measure(s);
            if (m > 1 || (m == 1 && !endsCvc(s))) {
                w = s;
            }
        }
        return w.endsWith("ll") && measure(cut(w, 1)) > 1 ? cut(w, 1) : w;
    }

    private static String cut(String w, int n) {
        return w.substring(0, w.length() - n);
    }

    private static boolean consonant(String w, int i) {
        char c = w.charAt(i);
        if ("aeiou".indexOf(c) >= 0) {
            return false;
        }
        return c != 'y' || i == 0 || !consonant(w, i - 1);
    }

    private static boolean hasVowel(String w) {
        for (int i = 0; i < w.length(); i++) {
            if (!consonant(w, i)) {
                return true;
            }
        }
        return false;
    }

    /** Number of vowel-to-consonant transitions. */
    private static int measure(String w) {
        int m = 0;
        for (int i = 1; i < w.length(); i++) {
            if (consonant(w, i) && !consonant(w, i - 1)) {
                m++;
            }
        }
        return m;
    }

    private static boolean doubleConsonant(String w) {
        int n = w.length();
        return n >= 2 && w.charAt(n - 1) == w.charAt(n - 2) && consonant(w, n - 1);
    }

    private static boolean endsCvc(String w) {
        int n = w.length();
        return n >= 3 && consonant(w, n - 3) && !consonant(w, n - 2) && consonant(w, n - 1)
            && "wxy".indexOf(w.charAt(n - 1)) < 0;
    }
}
