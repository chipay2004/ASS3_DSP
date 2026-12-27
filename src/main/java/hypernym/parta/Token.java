package hypernym.parta;

/** One node of a Biarcs dependency tree. */
public final class Token {
    public final String word;
    public final String pos;
    public final String label;
    /** 1-based index of the head token inside the same ngram, 0 for the root. */
    public final int head;

    public Token(String word, String pos, String label, int head) {
        this.word = word;
        this.pos = pos;
        this.label = label;
        this.head = head;
    }

    /** Penn Treebank noun tags: NN, NNS, NNP, NNPS. */
    public boolean isNoun() {
        return pos.startsWith("NN");
    }
}
