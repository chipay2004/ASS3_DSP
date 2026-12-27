package hypernym.parta;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.io.WritableComparable;
import org.apache.hadoop.io.WritableComparator;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Partitioner;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

/**
 * PARTNER A. Input: Biarcs files. Output: features file (see FeatureRecord),
 * holding only paths that connect at least DPMin different noun pairs.
 */
public final class Job1 {
    public static final String DPMIN = "hypernym.dpmin";

    private Job1() { }

    public static class PathMapper extends Mapper<LongWritable, Text, PathPairKey, LongWritable> {
        /** TODO A3: BiarcsLine.parse, then PathExtractor.extract, then write every record. */
        @Override
        protected void map(LongWritable offset, Text line, Context context)
                throws IOException, InterruptedException {
            BiarcsLine.parse(line.toString());
            throw new UnsupportedOperationException("TODO A3: PathMapper.map");
        }
    }

    /** Sums the counts of one (path, word1, word2). TODO A3. */
    public static class SumCombiner extends Reducer<PathPairKey, LongWritable, PathPairKey, LongWritable> {
        @Override
        protected void reduce(PathPairKey key, Iterable<LongWritable> counts, Context context)
                throws IOException, InterruptedException {
            throw new UnsupportedOperationException("TODO A3: SumCombiner.reduce");
        }
    }

    /** Sends all the pairs of one path to the same reducer. TODO A3: use key.path only. */
    public static class PathPartitioner extends Partitioner<PathPairKey, LongWritable> {
        @Override
        public int getPartition(PathPairKey key, LongWritable value, int numPartitions) {
            throw new UnsupportedOperationException("TODO A3: PathPartitioner.getPartition");
        }
    }

    /** Puts all the pairs of one path in one reduce call. TODO A3: compare key.path only. */
    public static class PathGrouping extends WritableComparator {
        public PathGrouping() {
            super(PathPairKey.class, true);
        }

        @Override
        @SuppressWarnings("rawtypes")
        public int compare(WritableComparable a, WritableComparable b) {
            throw new UnsupportedOperationException("TODO A3: PathGrouping.compare");
        }
    }

    /**
     * TODO A3: one call per path, with its pairs arriving sorted.
     *  - The key object changes while you iterate over the values. Copy it before you keep it.
     *  - Hold pairs in memory only until DPMin different ones were seen, then write them all
     *    and keep writing directly. Below DPMin, write nothing.
     */
    public static class DpMinReducer extends Reducer<PathPairKey, LongWritable, NullWritable, Text> {
        private int dpMin;

        @Override
        protected void setup(Context context) {
            dpMin = context.getConfiguration().getInt(DPMIN, 5);
        }

        @Override
        protected void reduce(PathPairKey key, Iterable<LongWritable> counts, Context context)
                throws IOException, InterruptedException {
            throw new UnsupportedOperationException("TODO A3: DpMinReducer.reduce, dpMin=" + dpMin);
        }
    }

    public static Job create(Configuration conf, String input, String output, int dpMin) throws IOException {
        Job job = Job.getInstance(conf, "Job 1: dependency paths");
        job.getConfiguration().setInt(DPMIN, dpMin);
        job.setJarByClass(Job1.class);
        job.setMapperClass(PathMapper.class);
        job.setCombinerClass(SumCombiner.class);
        job.setPartitionerClass(PathPartitioner.class);
        job.setGroupingComparatorClass(PathGrouping.class);
        // Without this the combiner would group by path only and merge different pairs.
        job.setCombinerKeyGroupingComparatorClass(FullKeyGrouping.class);
        job.setReducerClass(DpMinReducer.class);
        job.setMapOutputKeyClass(PathPairKey.class);
        job.setMapOutputValueClass(LongWritable.class);
        job.setOutputKeyClass(NullWritable.class);
        job.setOutputValueClass(Text.class);
        FileInputFormat.addInputPaths(job, input);
        FileOutputFormat.setOutputPath(job, new Path(output));
        return job;
    }

    /** Groups the combiner's input by the whole key, using PathPairKey.compareTo. */
    public static class FullKeyGrouping extends WritableComparator {
        public FullKeyGrouping() {
            super(PathPairKey.class, true);
        }
    }
}
