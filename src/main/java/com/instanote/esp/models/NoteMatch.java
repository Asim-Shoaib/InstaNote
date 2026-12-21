package com.instanote.esp.models;

/**
 * One note that matched a search: its id and a short snippet around the first match.
 *
 * @param id      the note's id
 * @param snippet up to 120 characters of the note, starting near the match
 */
public record NoteMatch(Long id, String snippet) {

    private static final int SNIPPET = 120;

    /**
     * @param note  a note of the user
     * @param query the text searched for, not blank
     * @return the match, with a snippet that starts a little before the query's first occurrence
     */
    public static NoteMatch of(Notes note, String query) {
        String text = note.getNotes();
        int at = Math.max(0, text.toLowerCase().indexOf(query.toLowerCase()) - 20);
        return new NoteMatch(note.getId(), text.substring(at, Math.min(text.length(), at + SNIPPET)));
    }
}
