package hypernym.partb;

import hypernym.common.Stemmer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

/** Loads hypernym.txt: word1 TAB word2 TAB True|False, with Windows (CRLF) line endings. */
public final class LabeledPairs {
    private LabeledPairs() { }

    /** The key used to look up a pair. Both words must already be stemmed. */
    public static String key(String stem1, String stem2) {
        return stem1 + "\t" + stem2;
    }

    /** Returns key(stem1, stem2) -> label for all the pairs in hypernym.txt. */
    public static Map<String, Boolean> load(Reader in) throws IOException {
        Map<String, Boolean> labels = new HashMap<>();
        Set<String> conflicts = new HashSet<>();
        BufferedReader reader = new BufferedReader(in);
        String line;
        while ((line = reader.readLine()) != null) {
            // trim removes spaces and leftover \r from Windows line endings
            String[] fields = line.trim().split("\t");
            if (fields.length != 3) {
                continue;
            }
            String stem1 = Stemmer.stem(fields[0]);
            String stem2 = Stemmer.stem(fields[1]);
            // like boy and boys, after stemming it is the same word
            if (stem1.equals(stem2)) {
                continue;
            }
            String pair = key(stem1, stem2);
            boolean label = fields[2].equals("True");
            Boolean oldLabel = labels.put(pair, label);
            // same pair with two different answers, we can't know which one is right
            if (oldLabel != null && oldLabel != label) {
                conflicts.add(pair);
            }
        }
        labels.keySet().removeAll(conflicts);
        return labels;
    }
}
