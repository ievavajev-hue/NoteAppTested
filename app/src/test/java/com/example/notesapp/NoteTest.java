package com.example.notesapp;

import org.junit.Test;

import static org.junit.Assert.*;

public class NoteTest {

    @Test
    public void constructor_setsNameAndContent() {
        Note note = new Note("Title", "Content");

        assertEquals("Title", note.getName());
        assertEquals("Content", note.getContent());
    }

    @Test
    public void name_isNotNull() {
        Note note = new Note("Test", "Body");
        assertNotNull(note.getName());
    }
}
