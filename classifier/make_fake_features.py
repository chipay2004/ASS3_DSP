"""PARTNER B. Makes a large fake features file, so Job 2 and the classifier can be built before Job 1 works.

Usage: python make_fake_features.py ../data/hypernym.txt ../out/fake-features.txt"""
import random
import sys


TRUE_PATHS = ["X ^pobj as ^prep Y", "X ^nsubj Y", "X ^conj other vamod Y", "X ^appos Y"]
FALSE_PATHS = ["X ^pobj in ^prep Y", "X ^nsubj left vdobj Y", "X ^dobj us vprep with vpobj Y", "X ^nsubj eat vdobj Y"]
COMMON_PATHS = ["X ^conj Y", "X ^pobj of ^prep Y", "X ^nn Y"]


def is_simple(word):
    """True for short words that look the same after stemming, like dog or fruit."""
    return word.isalpha() and 3 <= len(word) <= 5 and word[-1] in "bkmnprt"


def load_pairs(path):
    """Reads hypernym.txt and returns a list of (word1, word2, is_true)."""
    pairs = []
    with open(path, encoding="utf-8") as f:
        for line in f:
            word1, word2, label = line.strip().split("\t")
            # the features file has stemmed words, so keep only words the stemmer does not change
            if is_simple(word1) and is_simple(word2) and word1 != word2:
                pairs.append((word1, word2, label == "True"))
    return pairs


def make_paths(is_true):
    """Returns a dictionary of path -> count for one pair."""
    if is_true:
        usual, unusual = TRUE_PATHS, FALSE_PATHS
    else:
        usual, unusual = FALSE_PATHS, TRUE_PATHS
    paths = {}
    for _ in range(random.randint(2, 5)):
        # mostly the right paths, with some noise so it is not too easy
        group = random.choices([usual, COMMON_PATHS, unusual], weights=[60, 25, 15])[0]
        paths[random.choice(group)] = random.randint(1, 100)
    return paths


def make_unlabeled_pairs(pairs, amount):
    """Returns new pairs of the same words that do not appear in hypernym.txt."""
    known = {(word1, word2) for word1, word2, _ in pairs}
    unlabeled = []
    while len(unlabeled) < amount:
        word1 = random.choice(pairs)[0]
        word2 = random.choice(pairs)[1]
        if word1 != word2 and (word1, word2) not in known:
            known.add((word1, word2))
            # there is no real label here, it only decides which paths the pair gets
            unlabeled.append((word1, word2, random.choice([True, False])))
    return unlabeled


def main(labels_path, output_path):
    # same seed so every run gives the same file
    random.seed(1)
    pairs = load_pairs(labels_path)
    # the real file will have many pairs without a label, and Job 2 should skip them
    all_pairs = pairs + make_unlabeled_pairs(pairs, 1000)
    with open(output_path, "w", encoding="utf-8") as out:
        for word1, word2, is_true in all_pairs:
            for path, count in make_paths(is_true).items():
                out.write(f"{word1}\t{word2}\t{path}\t{count}\n")

if __name__ == "__main__":
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    main(*sys.argv[1:])
