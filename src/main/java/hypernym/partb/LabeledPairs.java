package hypernym.partb;

import java.io.IOException;
import java.io.Reader;
import java.util.Map;

/** Loads hypernym.txt: word1 TAB word2 TAB True|False, with Windows (CRLF) line endings. */
public final class LabeledPairs {
    private LabeledPairs() { }

    /** The key used to look up a pair. Both words must already be stemmed. */
    public static String key(String stem1, String stem2) {
        return stem1 + "\t" + stem2;
    }

    /**
     * TODO B2: return key(stem1, stem2) -> label.
     *  - Strip '\r', otherwise "True\r" is not recognised.
     *  - Stem both words with hypernym.common.Stemmer.
     *  - Merge duplicates, drop pairs that got both labels, and drop pairs whose two stems are equal.
     */
    public static Map<String, Boolean> load(Reader in) throws IOException {
        throw new UnsupportedOperationException("TODO B2: LabeledPairs.load");
    }
}
