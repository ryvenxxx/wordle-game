package academy.fiveletters.model;

public enum LetterMark {
    CORRECT("✅"),
    PARTIAL("\uD83D\uDFE1"),
    WRONG("❌");

    private final String emoji;

    LetterMark(String emoji) {
        this.emoji = emoji;
    }

    @Override
    public String toString() {
        return emoji;
    }
}
