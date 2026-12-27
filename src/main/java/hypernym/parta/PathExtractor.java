package hypernym.parta;

import hypernym.common.FeatureRecord;
import java.util.List;

/** Finds the shortest dependency path between every two nouns of one ngram. */
public final class PathExtractor {
    private PathExtractor() { }

    /**
     * TODO A2: return a record for every ordered pair of nouns, so each pair appears twice.
     *  - In a tree the shortest path goes from X up to the lowest common ancestor, then down to Y.
     *  - Stem the nouns and the words on the path with hypernym.common.Stemmer.
     *  - Write the path in the exact format described in FeatureRecord.
     *  - Decide what to do when both nouns have the same stem.
     */
    public static List<FeatureRecord> extract(BiarcsLine line) {
        throw new UnsupportedOperationException("TODO A2: PathExtractor.extract");
    }
}
