package com.example.assignment1.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class StudentStore(private val context: Context) {
    companion object {
        private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("studentInfo")
        private val STUDENT_INFO_KEY = stringPreferencesKey("student_info")
       private val STUDENT_ID_KEY = stringPreferencesKey("student_id")
        private val STUDENT_NAME_KEY = stringPreferencesKey("student_name")
        private val COURSE_NAME_KEY = stringPreferencesKey("course_name")
    }

    val getStudentInfo: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[STUDENT_INFO_KEY] ?: ""
    }

    suspend fun saveStudentInfo(studentInfo: String) {
        context.dataStore.edit { preferences ->
            preferences[STUDENT_INFO_KEY] = studentInfo
        }
    }
    val getStudentId: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[STUDENT_ID_KEY] ?: ""
    }

    suspend fun saveStudentId(studentId: String) {
        context.dataStore.edit { preferences ->
            preferences[STUDENT_ID_KEY] = studentId
        }
    }
    val getStudentName: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[STUDENT_NAME_KEY] ?: ""
    }

    suspend fun saveStudentName(studentName: String) {
        context.dataStore.edit { preferences ->
        preferences[STUDENT_NAME_KEY] = studentName
        }
    }
    val getCourseName: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[COURSE_NAME_KEY] ?: ""
    }

    suspend fun saveCourseName(courseName: String) {
        context.dataStore.edit { preferences ->
            preferences[COURSE_NAME_KEY] = courseName
        }
    }
}