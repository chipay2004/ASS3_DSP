# Assignment 3: Hypernym Detection

The system learns to detect noun pairs where the second word is a hypernym of the first (for example dog and animal), based on the dependency paths that connect them. Due January 14.

## Who does what

| Partner | Files | Work |
| --- | --- | --- |
| **A** | `parta/` | Biarcs parsing, path extraction, Job 1 |
| **B** | `partb/`, `classifier/` | Labeled pairs, Job 2, main program, classifier, error analysis |
| **Both** | `common/`, `samples/`, `docs/` | Change `common/` only after you both agree |

Every gap in the code is marked `TODO` with its task number. To list them all:

```bash
git grep -n "TODO" -- src classifier
```

### Partner A

- [ ] **A1** `BiarcsLine.parse`: parse a line into a tree
- [ ] **A2** `PathExtractor.extract`: shortest path between every two nouns
- [ ] **A3** `Job1` and `PathPairKey`: sum the counts and filter by DPMin
- [ ] **A4** Check the output against `samples/features-expected-dpmin2.txt`
- [ ] **A5** Run on 10 files, choose DPMin, and hand the output to partner B. After the merge, do the large run
- [ ] **A6** Design and Communication reports for Job 1

### Partner B

- [ ] **B1** `make_fake_features.py`: fake data to work with
- [ ] **B2** `LabeledPairs.load`: read and clean `hypernym.txt`
- [ ] **B3** `Job2`: one vector per labeled pair
- [ ] **B4** `train.py`: 10-fold cross validation with Precision, Recall and F1
- [ ] **B5** `Main`: launch on EMR (running both jobs in order is already wired)
- [ ] **B6** `analyze.py` and `docs/analysis.md`
- [ ] **B7** Run Job 2 on AWS over partner A's output
- [ ] **B8** Design and Communication reports for Job 2, and Results

## How the parts connect

Job 1 writes a features file and Job 2 reads it. The format is defined in `common/FeatureRecord.java`:

```
word1 TAB word2 TAB path TAB count
dog   anim   X ^pobj as ^prep Y   112
```

Partner B does not need to wait for Job 1. Use `samples/features-sample.txt` until the real output is ready.

## Running

You need Java 8 or later, Maven, and Hadoop (or EMR).

```bash
mvn package

# Partner A
hadoop jar target/hypernym-detection.jar job1 samples/biarcs-mini.txt output/features 2

# Partner B
hadoop jar target/hypernym-detection.jar job2 samples/features-sample.txt samples/hypernym-mini.txt output/vectors

# Everything
hadoop jar target/hypernym-detection.jar all samples/biarcs-mini.txt samples/hypernym-mini.txt output/all 1
```

The output folder must not exist before a run. Until the code is filled in, a run stops with a `TODO` message.

## Git

Each partner works on his own branch, `part-a` or `part-b`. Merge into `main` once your part works on the sample files. Never commit AWS keys or Biarcs files.
