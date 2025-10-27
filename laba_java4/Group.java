class Group {
    private final String word;
    private final int length;

    public Group(String word) {
        this.word = word;
        this.length = word.length();
    }

    public String getWord() {
        return word;
    }

    public int getLength() {
        return length;
    }

    @Override
    public String toString() {
        return word;
    }
}
