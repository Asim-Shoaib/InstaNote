package com.instanote.esp.models;

/** Short view of a note for list screens: id, word count and the first words. */
public class NoteSummary {
    private static final int PREVIEW_CHARS = 120;

    private final Long id;
    private final int wordCount;
    private final String preview;

    public NoteSummary(Long id, int wordCount, String preview) {
        this.id = id;
        this.wordCount = wordCount;
        this.preview = preview;
    }

    public static NoteSummary from(Notes note) {
        String text = note.getNotes() == null ? "" : note.getNotes().trim();
        int words = text.isEmpty() ? 0 : text.split("\\s+").length;
        String preview = text.length() <= PREVIEW_CHARS ? text : text.substring(0, PREVIEW_CHARS) + "...";
        return new NoteSummary(note.getId(), words, preview);
    }

    public Long getId() {
        return id;
    }

    public int getWordCount() {
        return wordCount;
    }

    public String getPreview() {
        return preview;
    }
}
