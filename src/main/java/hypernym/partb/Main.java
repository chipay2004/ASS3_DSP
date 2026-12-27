package hypernym.partb;

import hypernym.parta.Job1;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.conf.Configured;
import org.apache.hadoop.util.Tool;
import org.apache.hadoop.util.ToolRunner;

/**
 * PARTNER B. Each partner can run his own job alone:
 * <pre>
 * job1 BIARCS_INPUT FEATURES_OUTPUT DPMIN
 * job2 FEATURES_INPUT HYPERNYM_TXT VECTORS_OUTPUT
 * all  BIARCS_INPUT HYPERNYM_TXT OUTPUT_DIR DPMIN
 * </pre>
 * TODO B5: launch this on EMR, and save the counters each run prints (docs/communication.md needs them).
 */
public final class Main extends Configured implements Tool {
    private static final String USAGE = "Usage:\n"
        + "  job1 BIARCS_INPUT FEATURES_OUTPUT DPMIN\n"
        + "  job2 FEATURES_INPUT HYPERNYM_TXT VECTORS_OUTPUT\n"
        + "  all  BIARCS_INPUT HYPERNYM_TXT OUTPUT_DIR DPMIN";

    @Override
    public int run(String[] a) throws Exception {
        String mode = a.length == 0 ? "" : a[0];
        if (mode.equals("job1") && a.length == 4) {
            return job1(a[1], a[2], Integer.parseInt(a[3]));
        }
        if (mode.equals("job2") && a.length == 4) {
            return job2(a[1], a[2], a[3]);
        }
        if (mode.equals("all") && a.length == 5) {
            String features = a[3] + "/features";
            int code = job1(a[1], features, Integer.parseInt(a[4]));
            return code != 0 ? code : job2(features, a[2], a[3] + "/vectors");
        }
        System.err.println(USAGE);
        return 2;
    }

    private int job1(String input, String output, int dpMin) throws Exception {
        return Job1.create(getConf(), input, output, dpMin).waitForCompletion(true) ? 0 : 1;
    }

    private int job2(String features, String labels, String output) throws Exception {
        return Job2.create(getConf(), features, labels, output).waitForCompletion(true) ? 0 : 1;
    }

    public static void main(String[] args) throws Exception {
        System.exit(ToolRunner.run(new Configuration(), new Main(), args));
    }
}
