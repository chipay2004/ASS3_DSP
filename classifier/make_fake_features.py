"""PARTNER B. Makes a large fake features file, so Job 2 and the classifier can be built before Job 1 works.

Usage: python make_fake_features.py ../samples/features-sample.txt fake-features.txt
"""
import sys


def main(sample_path, output_path):
    # TODO B1: write many lines in the format of samples/features-sample.txt.
    # Include pairs that are not in hypernym.txt, and give True pairs different paths from False pairs.
    raise NotImplementedError("TODO B1: make_fake_features")


if __name__ == "__main__":
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    main(*sys.argv[1:])
