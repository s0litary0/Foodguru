//package com.example.foodguru.data.local
//
//import android.content.Context
//import androidx.datastore.core.CorruptionException
//import androidx.datastore.core.DataStore
//import androidx.datastore.core.Serializer
//import androidx.datastore.dataStore
//import kotlinx.coroutines.CoroutineScope
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.SupervisorJob
//import kotlinx.serialization.Serializable
//import kotlinx.serialization.SerializationException
//import kotlinx.serialization.json.Json
//import java.io.InputStream
//import java.io.OutputStream
//
//
//@Serializable
//data class Settings(
//    val id: Int = 0,
//    val name: String = "",
//    val email: String = "",
//    val imageUrl: String? = null
//)
//
//
//object SettingsSerializer : Serializer<Settings> {
//
//    override val defaultValue: Settings = Settings(exampleCounter = 0)
//
//    override suspend fun readFrom(input: InputStream): Settings =
//        try {
//            Json.decodeFromString(Settings.serializer(), input.readBytes().decodeToString())
//        } catch (serialization: SerializationException) {
//            throw CorruptionException("Unable to read Settings", serialization)
//        }
//
//    override suspend fun writeTo(t: Settings, output: OutputStream) {
//        output.write(Json.encodeToString(Settings.serializer(), t).encodeToByteArray())
//    }
//}
//
//val Context.dataStore: DataStore<Settings> by
//dataStore(
//    fileName = "settings.json",
//    serializer = SettingsSerializer,
//    scope = CoroutineScope(Dispatchers.IO + SupervisorJob()),
//)