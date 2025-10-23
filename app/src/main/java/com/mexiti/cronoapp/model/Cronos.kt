/*package com.mexiti.cronoapp.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cronos")
data class Cronos(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "crono")
    val crono:Long
)*/


package com.mexiti.cronoapp.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cronos")
data class Cronos(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "crono")
    val crono: Long,
    // Nuevo: Tipo de dato Double (para precisión)
    @ColumnInfo(name = "latitude")
    val latitude: Double,
    // Nuevo: Tipo de dato Boolean (para estado)
    @ColumnInfo(name = "is_favorite")
    val isFavorite: Boolean
)

