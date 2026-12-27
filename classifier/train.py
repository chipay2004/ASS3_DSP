"""PARTNER B. 10-fold cross validation over the vectors that Job 2 wrote.

Usage: python train.py VECTORS_FILE PREDICTIONS_OUTPUT
"""
import sys


def load_vectors(path):
    """TODO B4: return (pairs, features, labels).

    Each line is word1 TAB word2 TAB True|False TAB path=count TAB ...
    A path may contain '=', so split each feature on the last '=' only.
    """
    raise NotImplementedError("TODO B4: load_vectors")


def cross_validate(pairs, features, labels):
    """TODO B4: return one prediction per pair, from the fold that did not train on it.

    Keep (a, b) and (b, a) in the same fold, for example with GroupKFold(n_splits=10).
    """
    raise NotImplementedError("TODO B4: cross_validate")


def report(labels, predictions):
    """TODO B4: print Precision, Recall and F1 (for docs/results.md)."""
    raise NotImplementedError("TODO B4: report")


def save_predictions(path, pairs, labels, predictions):
    """TODO B4: write word1, word2, label, prediction. analyze.py reads this file."""
    raise NotImplementedError("TODO B4: save_predictions")


def main(vectors_path, predictions_path):
    pairs, features, labels = load_vectors(vectors_path)
    predictions = cross_validate(pairs, features, labels)
    report(labels, predictions)
    save_predictions(predictions_path, pairs, labels, predictions)


if __name__ == "__main__":
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    main(*sys.argv[1:])
