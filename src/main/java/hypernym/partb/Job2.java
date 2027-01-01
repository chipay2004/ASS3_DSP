package hypernym.partb;

import hypernym.common.FeatureRecord;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;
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

    /** Key: word1 TAB word2 TAB label. Value: path=count. */
    public static class JoinMapper extends Mapper<LongWritable, Text, Text, Text> {
        private Map<String, Boolean> labels;

        /** Runs once before the first map call and loads the small table to memory. */
        @Override
        protected void setup(Context context) throws IOException {
            // Hadoop copied hypernym.txt to every machine under this name
            try (Reader in = Files.newBufferedReader(Paths.get(LABELS_LINK))) {
                labels = LabeledPairs.load(in);
            }
        }

        /** Joins one features line with its label. Pairs without a label are skipped. */
        @Override
        protected void map(LongWritable offset, Text line, Context context) throws IOException, InterruptedException {
            FeatureRecord record = FeatureRecord.parse(line.toString());
            Boolean label = labels.get(LabeledPairs.key(record.word1, record.word2));
            // most pairs in the corpus are not in hypernym.txt
            if (label == null) {
                return;
            }
            String key = record.word1 + "\t" + record.word2 + "\t" + (label ? "True" : "False");
            context.write(new Text(key), new Text(record.path + "=" + record.count));
        }
    }


    /** Merges all the features of one pair into one line, the vector of the pair. */
    public static class VectorReducer extends Reducer<Text, Text, NullWritable, Text> {
        @Override
        protected void reduce(Text pair, Iterable<Text> features, Context context) throws IOException, InterruptedException {
            StringBuilder merged = new StringBuilder();
            for (Text feature : features) {
                merged.append("\t").append(feature);
            }
            // the pair already has the label in it so there is no need for a separate key
            context.write(NullWritable.get(), new Text(pair + merged.toString()));
        }
    }

    public static Job create(Configuration conf, String features, String labels, String output) throws IOException {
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
