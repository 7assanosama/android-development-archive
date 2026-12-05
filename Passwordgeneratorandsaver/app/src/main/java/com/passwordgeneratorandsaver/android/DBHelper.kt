package com.passwordgeneratorandsaver.android

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteConstraintException
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteException
import android.database.sqlite.SQLiteOpenHelper

import java.util.ArrayList

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    private val TABLE_NAME = "passwords"
    private val COLUMN_ID = "id"
    private val COLUMN_TITLE = "title"
    private val COLUMN_PASS = "pass"

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(SQL_CREATE_ENTRIES)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // This database is only a cache for online data, so its upgrade policy is
        // to simply to discard the data and start over
        db.execSQL(SQL_DELETE_ENTRIES)
        onCreate(db)
    }

    override fun onDowngrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        onUpgrade(db, oldVersion, newVersion)
    }

    @Throws(SQLiteConstraintException::class)
    fun insertPassword(passwordModel: PasswordModel): Boolean {
        // Gets the data repository in write mode
        val db = writableDatabase

        // Create a new map of values, where column names are the keys
        val values = ContentValues()
        values.put(COLUMN_ID, passwordModel.id)
        values.put(COLUMN_TITLE, passwordModel.title)
        values.put(COLUMN_PASS, passwordModel.pass)

        // Insert the new row, returning the primary key value of the new row
        db.insert(TABLE_NAME, null, values)

        return true
    }

    @Throws(SQLiteConstraintException::class)
    fun deletePassword(id: String): Boolean {
        // Gets the data repository in write mode
        val db = writableDatabase
        // Define 'where' part of query.
        val selection = "$COLUMN_ID LIKE ?"
        // Specify arguments in placeholder order.
        val selectionArgs = arrayOf(id)
        // Issue SQL statement.
        db.delete(TABLE_NAME, selection, selectionArgs)

        return true
    }

    @Throws(SQLiteConstraintException::class)
    fun updatePassword(passwordModel: PasswordModel): Boolean {
        // Gets the data repository in write mode
        val db = writableDatabase

        // Create a new map of values, where column names are the keys
        val values = ContentValues()
        values.put(COLUMN_ID, passwordModel.id)
        values.put(COLUMN_TITLE, passwordModel.title)
        values.put(COLUMN_PASS, passwordModel.pass)

        db.update(TABLE_NAME, values, "$COLUMN_ID=?",  arrayOf(passwordModel.id))

        return true
    }

    @SuppressLint("Range")
    fun readPassword(id: String): ArrayList<PasswordModel> {
        val passwords = ArrayList<PasswordModel>()
        val db = writableDatabase
        val cursor: Cursor?
        try {
            cursor = db.rawQuery("select * from $TABLE_NAME WHERE $COLUMN_ID='$id'", null)
        } catch (e: SQLiteException) {
            // if table not yet present, create it
            db.execSQL(SQL_CREATE_ENTRIES)
            return ArrayList()
        }

        var title: String
        var pass: String
        if (cursor!!.moveToFirst()) {
            while (!cursor.isAfterLast) {
                title = cursor.getString(cursor.getColumnIndex(COLUMN_TITLE))
                pass = cursor.getString(cursor.getColumnIndex(COLUMN_PASS))

                passwords.add(PasswordModel(id, title, pass))
                cursor.moveToNext()
            }
        }
        cursor.close()
        return passwords
    }

    @SuppressLint("Range")
    fun readAllPasswords(): ArrayList<PasswordModel> {
        val passwords = ArrayList<PasswordModel>()
        val db = writableDatabase
        val cursor: Cursor?
        try {
            cursor = db.rawQuery("select * from $TABLE_NAME ORDER BY cast($COLUMN_ID as REAL) DESC", null)
        } catch (e: SQLiteException) {
            db.execSQL(SQL_CREATE_ENTRIES)
            return ArrayList()
        }

        var id: String
        var title: String
        var pass: String
        if (cursor!!.moveToFirst()) {
            while (!cursor.isAfterLast) {
                id = cursor.getString(cursor.getColumnIndex(COLUMN_ID))
                title = cursor.getString(cursor.getColumnIndex(COLUMN_TITLE))
                pass = cursor.getString(cursor.getColumnIndex(COLUMN_PASS))

                passwords.add(PasswordModel(id, title, pass))
                cursor.moveToNext()
            }
        }
        cursor.close()
        return passwords
    }

    companion object {
        // If you change the database schema, you must increment the database version.
        const val DATABASE_VERSION = 1
        const val DATABASE_NAME = "passwordsDataBase.db"

        private const val SQL_CREATE_ENTRIES =
            "CREATE TABLE passwords (id TEXT PRIMARY KEY, title TEXT, pass TEXT)"

        private const val SQL_DELETE_ENTRIES = "DROP TABLE IF EXISTS passwords"
    }

}
