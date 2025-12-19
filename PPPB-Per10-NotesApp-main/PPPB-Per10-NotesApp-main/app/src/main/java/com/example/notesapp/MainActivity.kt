package com.example.notesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.notesapp.ui.theme.NotesAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NotesAppTheme {
                val vm: NoteViewModel = viewModel()
                val notes = vm.notes.collectAsState(initial = emptyList()).value

                NoteScreen(
                    notes = notes,
                    onAdd = vm::add,
                    onUpdate = vm::update,
                    onDelete = vm::delete
                )
            }
        }
    }
}
