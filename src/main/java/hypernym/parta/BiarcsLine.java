package hypernym.parta;

import java.util.List;

/**
 * One parsed Biarcs line:
 * <pre>head_word TAB token token ... TAB total_count TAB counts_by_year</pre>
 * where each token is word/pos/label/head.
 *
 * Check this format against the dataset README before you write the parser.
 */
public final class BiarcsLine {
    public final List<Token> tokens;
    public final long count;

    public BiarcsLine(List<Token> tokens, long count) {
        this.tokens = tokens;
        this.count = count;
    }

    /**
     * Returns null for a malformed line, so the mapper can count it and skip it.
     *
     * TODO A1: parse the line.
     *  - The word itself may contain '/', so split each token from the right.
     *  - Reject a token whose head index is not a number or is out of range.
     */
    public static BiarcsLine parse(String line) {
        throw new UnsupportedOperationException("TODO A1: BiarcsLine.parse");
    }
}
