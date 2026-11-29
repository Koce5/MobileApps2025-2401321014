package com.example.myapplication

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NoteSummaryTest {

    @Test
    fun note_defaultsAndFields_areStoredCorrectly() {
        val note = Note(
            title = "Лекция 4 - Room",
            content = "Entity, DAO и Database",
            isDone = false
        )

        assertEquals("Лекция 4 - Room", note.title)
        assertEquals("Entity, DAO и Database", note.content)
        assertFalse(note.isDone)
    }

    @Test
    fun note_togglingIsDone_updatesState() {
        val note = Note(
            title = "Курсова задача",
            content = "Подготовка на презентация",
            isDone = false
        )
        val completed = note.copy(isDone = true)

        assertTrue(completed.isDone)
    }
}