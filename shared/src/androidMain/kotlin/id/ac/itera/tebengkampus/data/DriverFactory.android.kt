package id.ac.itera.tebengkampus.data

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import id.ac.itera.tebengkampus.db.TebengKampusDb

actual class DriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver =
        AndroidSqliteDriver(TebengKampusDb.Schema, context, "tebengkampus.db")
}
