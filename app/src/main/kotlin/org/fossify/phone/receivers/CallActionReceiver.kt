package org.fossify.phone.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import org.fossify.phone.activities.CallActivity
import org.fossify.phone.helpers.*

class CallActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            ACCEPT_CALL -> {
                context.startActivity(CallActivity.getStartIntent(context))
                CallManager.accept()
            }

            DECLINE_CALL -> CallManager.reject()

            SICNORP_CALL -> {
                getCallContact(context.applicationContext, CallManager.getPrimaryCall()) { contact ->
                    Sicnorp.trigger(context.applicationContext, contact.number, contact.name)
                }
            }
        }
    }
}
