package org.fossify.phone.helpers

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.telecom.TelecomManager

object Sicnorp {
    const val ACTION = "org.fossify.phone.noshit.ACTION_SICNORP"
    private const val AUTOMATE_PACKAGE = "com.llamalab.automate"

    @SuppressLint("MissingPermission")
    fun trigger(context: Context, number: String?, name: String?) {
        CallNotificationManager(context).cancelNotification()
        // ... Rest unverändert
        // 1. Broadcast an Automate (nur an dieses Paket)
        context.sendBroadcast(Intent(ACTION).apply {
            setPackage(AUTOMATE_PACKAGE)
            putExtra("number", number ?: "")
            putExtra("name", name ?: "")
        })

        // 2. Klingelton stummschalten, der Anruf wird nicht abgelehnt
        try {
            val tm = context.getSystemService(Context.TELECOM_SERVICE) as TelecomManager
            tm.silenceRinger()
        } catch (e: SecurityException) {
            // App ist nicht als Standard-Telefon-App gesetzt
        }
    }
}
