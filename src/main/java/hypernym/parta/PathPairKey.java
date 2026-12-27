package hypernym.parta;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.io.WritableComparable;

/** Composite key of Job 1: (path, word1, word2). */
public class PathPairKey implements WritableComparable<PathPairKey> {
    public final Text path = new Text();
    public final Text word1 = new Text();
    public final Text word2 = new Text();

    public void set(String path, String word1, String word2) {
        this.path.set(path);
        this.word1.set(word1);
        this.word2.set(word2);
    }

    @Override
    public void write(DataOutput out) throws IOException {
        path.write(out);
        word1.write(out);
        word2.write(out);
    }

    @Override
    public void readFields(DataInput in) throws IOException {
        path.readFields(in);
        word1.readFields(in);
        word2.readFields(in);
    }

    /** TODO A3: order by path, then word1, then word2. */
    @Override
    public int compareTo(PathPairKey other) {
        throw new UnsupportedOperationException("TODO A3: PathPairKey.compareTo");
    }

    // TODO A3: add equals and hashCode over the three fields.
}
