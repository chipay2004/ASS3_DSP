"""PARTNER B. Picks 5 pairs from each of TP, FP, TN, FN and prints them with their features.

Usage: python analyze.py VECTORS_FILE PREDICTIONS_FILE
"""
import sys


def main(vectors_path, predictions_path):
    # TODO B6: the output goes into docs/analysis.md, with an explanation for the FP and FN pairs.
    raise NotImplementedError("TODO B6: analyze")


if __name__ == "__main__":
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    main(*sys.argv[1:])
