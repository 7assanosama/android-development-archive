package com.quran_for_phone.android

import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences


class PrefManger// int 0 is for making the prefernce file private
@SuppressLint("NotConstructor") constructor(context: Context) {
    var sharedPreferences: SharedPreferences
    var editor: SharedPreferences.Editor

    //SharedPreferences name
    private val prefName = "quran"

    //keys
    private val lastPage = "lp"
    private val viewType = "vertical"
    private val BOOKMARKS = "b"
    private val z1 = "z1"
    private val z2 = "z2"
    private val z3 = "z3"
    private val z4 = "z4"
    private val time = "t"

    init {
        val modePrivate = 0
        sharedPreferences = context.getSharedPreferences(prefName, modePrivate)
        editor = sharedPreferences.edit()
    }

    fun setLastPage(value: Int) {
        editor.putInt(lastPage, value)
        editor.commit()
    }

    fun getLastPage(): Int {
        return sharedPreferences.getInt(lastPage, 0)
    }

    /*
    * 0 = vip
    * 1 = vertical
    * 2 = horizontal
    * */
    fun setViewType(value: Int) {
        editor.putInt(viewType, value)
        editor.commit()
    }

    fun getViewType(): Int {
        return sharedPreferences.getInt(viewType, 1)
    }

    fun setBookmarks(value: String?) {
        editor.putString(BOOKMARKS, value)
        editor.commit()
    }

    fun getBookmarks(): String? {
        return sharedPreferences.getString(BOOKMARKS, "")
    }

    fun setZ1(value: Boolean) {
        editor.putBoolean(z1, value)
        editor.commit()
    }

    fun setZ2(value: Boolean) {
        editor.putBoolean(z2, value)
        editor.commit()
    }

    fun setZ3(value: Boolean) {
        editor.putBoolean(z3, value)
        editor.commit()
    }

    fun setZ4(value: Boolean) {
        editor.putBoolean(z4, value)
        editor.commit()
    }

    fun setTime(value: Float) {
        editor.putFloat(time, value)
        editor.commit()
    }

    fun getZ1(): Boolean {
        return sharedPreferences.getBoolean(z1, true)
    }

    fun getZ2(): Boolean {
        return sharedPreferences.getBoolean(z2, true)
    }

    fun getZ3(): Boolean {
        return sharedPreferences.getBoolean(z3, true)
    }

    fun getZ4(): Boolean {
        return sharedPreferences.getBoolean(z4, true)
    }

    fun getTime(): Float {
        return sharedPreferences.getFloat(time, 9.0f)
    }
}
