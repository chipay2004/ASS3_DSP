package hypernym.partb;

import java.io.IOException;
import java.net.URI;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

/**
 * PARTNER B. Input: features file (see FeatureRecord). Output: one sparse vector per labeled pair:
 * <pre>word1 TAB word2 TAB True|False TAB path=count TAB path=count ...</pre>
 */
public final class Job2 {
    /** Local name of hypernym.txt inside the distributed cache. */
    public static final String LABELS_LINK = "labels.txt";

    private Job2() { }

    /** Key: word1 TAB word2. Value: path=count. */
    public static class JoinMapper extends Mapper<LongWritable, Text, Text, Text> {
        /** TODO B3: load LABELS_LINK with LabeledPairs.load. */
        @Override
        protected void setup(Context context) throws IOException {
            throw new UnsupportedOperationException("TODO B3: JoinMapper.setup");
        }

        /** TODO B3: FeatureRecord.parse, and write only pairs that have a label. */
        @Override
        protected void map(LongWritable offset, Text line, Context context)
                throws IOException, InterruptedException {
            throw new UnsupportedOperationException("TODO B3: JoinMapper.map");
        }
    }

    public static class VectorReducer extends Reducer<Text, Text, NullWritable, Text> {
        /** TODO B3: join all the features of one pair into one line, with its label. */
        @Override
        protected void reduce(Text pair, Iterable<Text> features, Context context)
                throws IOException, InterruptedException {
            throw new UnsupportedOperationException("TODO B3: VectorReducer.reduce");
        }
    }

    public static Job create(Configuration conf, String features, String labels, String output)
            throws IOException {
        Job job = Job.getInstance(conf, "Job 2: feature vectors");
        job.setJarByClass(Job2.class);
        Path labelsPath = new Path(labels);
        labelsPath = labelsPath.getFileSystem(conf).makeQualified(labelsPath);
        job.addCacheFile(URI.create(labelsPath.toUri() + "#" + LABELS_LINK));
        job.setMapperClass(JoinMapper.class);
        job.setReducerClass(VectorReducer.class);
        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(Text.class);
        job.setOutputKeyClass(NullWritable.class);
        job.setOutputValueClass(Text.class);
        FileInputFormat.addInputPaths(job, features);
        FileOutputFormat.setOutputPath(job, new Path(output));
        return job;
    }
}
