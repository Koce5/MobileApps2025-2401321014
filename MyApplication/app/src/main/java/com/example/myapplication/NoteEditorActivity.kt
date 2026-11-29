package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.ActivityNoteEditorBinding

class NoteEditorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNoteEditorBinding
    private val noteViewModel: NoteViewModel by viewModels()

    private var editingNoteId: Int = 0
    private var editingIsDone: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNoteEditorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.editorRoot) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        editingNoteId = intent.getIntExtra(EXTRA_NOTE_ID, 0)
        val initialTitle = intent.getStringExtra(EXTRA_NOTE_TITLE).orEmpty()
        val initialContent = intent.getStringExtra(EXTRA_NOTE_CONTENT).orEmpty()
        val initialCourse = intent.getStringExtra(EXTRA_NOTE_COURSE).orEmpty()
        editingIsDone = intent.getBooleanExtra(EXTRA_NOTE_IS_DONE, false)

        if (editingNoteId != 0) {
            binding.tvEditorTitle.text = "Редакция на бележка"
            binding.etTitle.setText(initialTitle)
            binding.etCourse.setText(initialCourse)
            binding.etContent.setText(initialContent)
        }

        binding.btnSaveNote.setOnClickListener {
            saveNote()
        }

        binding.btnShareNote.setOnClickListener {
            shareNote()
        }
    }

    private fun saveNote() {
        val title = binding.etTitle.text?.toString()?.trim().orEmpty()
        val course = binding.etCourse.text?.toString()?.trim().orEmpty()
        val content = binding.etContent.text?.toString()?.trim().orEmpty()

        if (title.isEmpty()) {
            binding.tilTitle.error = "Въведи заглавие"
            return
        }
        binding.tilTitle.error = null

        if (editingNoteId == 0) {
            noteViewModel.insert(title = title, content = content, courseName = course)
        } else {
            noteViewModel.update(
                Note(
                    id = editingNoteId,
                    title = title,
                    content = content,
                    courseName = course,
                    isDone = editingIsDone
                )
            )
        }

        finish()
    }

    private fun shareNote() {
        val title = binding.etTitle.text?.toString()?.trim().orEmpty()
        val course = binding.etCourse.text?.toString()?.trim().orEmpty()
        val content = binding.etContent.text?.toString()?.trim().orEmpty()

        val shareBody = buildString {
            if (title.isNotEmpty()) appendLine(title)
            if (course.isNotEmpty()) appendLine("Курс: $course")
            if (content.isNotEmpty()) {
                appendLine()
                append(content)
            }
        }.trim()

        if (shareBody.isEmpty()) {
            Toast.makeText(this, "Няма текст за споделяне", Toast.LENGTH_SHORT).show()
            return
        }

        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, if (title.isNotEmpty()) title else "Course Note")
            putExtra(Intent.EXTRA_TEXT, shareBody)
        }
        startActivity(Intent.createChooser(shareIntent, "Сподели бележката"))
    }

    companion object {
        const val EXTRA_NOTE_ID = "extra_note_id"
        const val EXTRA_NOTE_TITLE = "extra_note_title"
        const val EXTRA_NOTE_CONTENT = "extra_note_content"
        const val EXTRA_NOTE_COURSE = "extra_note_course"
        const val EXTRA_NOTE_IS_DONE = "extra_note_is_done"
    }
}