package com.example.notesapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun NoteScreen(
    notes: List<Note>,
    onAdd: (String) -> Unit,
    onUpdate: (Note) -> Unit,
    onDelete: (Note) -> Unit
) {
    var text by remember { mutableStateOf("") }
    var editing by remember { mutableStateOf<Note?>(null) }

    Column(Modifier.padding(16.dp)) {

        Row(Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("Catatan") },
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                if (editing == null) onAdd(text)
                else {
                    onUpdate(editing!!.copy(text = text))
                    editing = null
                }
                text = ""
            }) {
                Text(if (editing == null) "Tambah" else "Simpan")
            }
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(notes) { note ->
                Card(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Row(
                        Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            note.text,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = {
                            editing = note
                            text = note.text
                        }) {
                            Icon(Icons.Default.Edit, contentDescription = null)
                        }
                        IconButton(onClick = { onDelete(note) }) {
                            Icon(Icons.Default.Delete, contentDescription = null)
                        }
                    }
                }
            }
        }
    }
}
