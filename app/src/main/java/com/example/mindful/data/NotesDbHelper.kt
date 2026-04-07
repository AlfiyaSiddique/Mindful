package com.example.mindful.data

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

private const val DATABASE_NAME = "NotesDB_68"
private const val DATABASE_VERSION = 1
private const val TABLE_NAME = "notes_68"

class NotesDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    override fun onCreate(db: SQLiteDatabase) {
        val create = """
            CREATE TABLE $TABLE_NAME (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT,
                description TEXT,
                image_path TEXT,
                date INTEGER,
                note_type TEXT
            )
        """.trimIndent()
        db.execSQL(create)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun insertNote(note: Note): Long {
        val db = writableDatabase
        val cv = ContentValues().apply {
            put("title", note.title)
            put("description", note.description)
            put("image_path", note.imagePath)
            put("date", note.date)
            put("note_type", note.noteType)
        }
        return db.insert(TABLE_NAME, null, cv)
    }

    fun deleteNote(id: Int) {
        val db = writableDatabase
        db.delete(TABLE_NAME, "id = ?", arrayOf(id.toString()))
    }

    fun getAllNotes(): List<Note> {
        val db = readableDatabase
        val cursor: Cursor = db.query(TABLE_NAME, null, null, null, null, null, "date DESC")
        val list = mutableListOf<Note>()
        cursor.use {
            while (it.moveToNext()) {
                try {
                    val id = it.getInt(it.getColumnIndexOrThrow("id"))
                    val title = it.getString(it.getColumnIndexOrThrow("title")) ?: "Untitled"
                    val description = it.getString(it.getColumnIndexOrThrow("description")) ?: ""
                    val imagePath = it.getString(it.getColumnIndexOrThrow("image_path"))
                    val date = it.getLong(it.getColumnIndexOrThrow("date"))
                    val noteType = it.getString(it.getColumnIndexOrThrow("note_type")) ?: "general"
                    list.add(Note(id = id, title = title, description = description, imagePath = imagePath, date = date, noteType = noteType))
                } catch (e: Exception) {
                    // Skip notes with corrupted data
                    continue
                }
            }
        }
        return list
    }
}
