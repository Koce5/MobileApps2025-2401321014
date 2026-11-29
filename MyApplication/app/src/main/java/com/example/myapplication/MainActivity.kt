package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val noteViewModel: NoteViewModel by viewModels()
    private lateinit var noteAdapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        noteAdapter = NoteAdapter(
            onNoteClick = { note ->
                val intent = Intent(this, NoteEditorActivity::class.java).apply {
                    putExtra(NoteEditorActivity.EXTRA_NOTE_ID, note.id)
                    putExtra(NoteEditorActivity.EXTRA_NOTE_TITLE, note.title)
                    putExtra(NoteEditorActivity.EXTRA_NOTE_CONTENT, note.content)
                    putExtra(NoteEditorActivity.EXTRA_NOTE_COURSE, note.courseName)
                    putExtra(NoteEditorActivity.EXTRA_NOTE_IS_DONE, note.isDone)
                }
                startActivity(intent)
            },
            onToggleDone = { note ->
                noteViewModel.toggleDone(note)
            },
            onDeleteClick = { note ->
                AlertDialog.Builder(this)
                    .setTitle("Изтриване")
                    .setMessage("Да изтрия ли бележката \"${note.title}\"?")
                    .setPositiveButton("Да") { _, _ ->
                        noteViewModel.delete(note)
                    }
                    .setNegativeButton("Отказ", null)
                    .show()
            }
        )

        binding.rvNotes.layoutManager = LinearLayoutManager(this)
        binding.rvNotes.adapter = noteAdapter

        noteViewModel.allNotes.observe(this) { notes ->
            noteAdapter.submitList(notes)
            binding.tvEmptyState.visibility = if (notes.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.fabAddNote.setOnClickListener {
            startActivity(Intent(this, NoteEditorActivity::class.java))
        }
    }
}