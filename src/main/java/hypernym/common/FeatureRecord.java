package hypernym.common;

/**
 * One line of the features file: the output of Job 1 and the input of Job 2.
 *
 * <pre>word1 TAB word2 TAB path TAB count</pre>
 *
 * SHARED: change this only after both partners agree.
 *
 * <ul>
 *   <li>word1 and word2 are stemmed with {@link Stemmer}.</li>
 *   <li>The path always reads from word1 (X) to word2 (Y), and never contains the two nouns.</li>
 *   <li>^label = one step up to the head, vlabel = one step down to a child.
 *       The label is always the one on the child side of that edge.</li>
 *   <li>Every pair is written in both directions.</li>
 * </ul>
 *
 * Example, from "animals such as dogs":
 * <pre>
 * dog   anim  X ^pobj as ^prep Y    112
 * anim  dog   X vprep as vpobj Y    112
 * </pre>
 */
public final class FeatureRecord {
    public static final String SEP = "\t";
    public static final char UP = '^';
    public static final char DOWN = 'v';

    public final String word1;
    public final String word2;
    public final String path;
    public final long count;

    public FeatureRecord(String word1, String word2, String path, long count) {
        this.word1 = word1;
        this.word2 = word2;
        this.path = path;
        this.count = count;
    }

    public static FeatureRecord parse(String line) {
        String[] f = line.split(SEP, -1);
        if (f.length != 4) {
            throw new IllegalArgumentException("Expected 4 fields, got " + f.length + ": " + line);
        }
        return new FeatureRecord(f[0], f[1], f[2], Long.parseLong(f[3].trim()));
    }

    @Override
    public String toString() {
        return word1 + SEP + word2 + SEP + path + SEP + count;
    }
}
