package com.zirakusa.sms.mcp

import android.content.Context
import androidx.core.content.edit
import com.zirakusa.sms.BuildConfig

/**
 * This app's tools for Arka (Gateway Hub), answered on the phone over Android IPC only (FAMILIA.md §3): no server, port,
 * relay or stored token. [HubLinkProvider] (module `familia` › hub) checks it is Arka, the switch and the signature.
 */
object McpMode {
    /** Called on the main thread after a tool changed the places or got a new forecast, so the screen reloads them. */
    var onChanged: () -> Unit = {}

    private var prefs: android.content.SharedPreferences? = null
    /** The handler's key, made fresh in memory each start: it never leaves the app (Arka is checked by `familia` › hub). */
    private val token = Token(Token.secret())

    fun load(context: Context) {
        if (prefs != null) return
        val app = context.applicationContext
        val p = app.getSharedPreferences("mcp", Context.MODE_PRIVATE)
        prefs = p
        // The old Modo MCP kept a hub token, the relay key and the device id here: gone with it.
        p.edit { listOf("arka", "relay", "device", "redirect", "tokens", "enabled").forEach(::remove) }
        data = LiveData(app)
    }

    private var data: SmsData? = null

    /** One JSON-RPC request from Arka (through [HubLinkProvider]). Null before [load]. */
    fun local(body: String): String? {
        val d = data ?: return null
        return kotlinx.coroutines.runBlocking {
            McpHandler({ listOf(token) }, d, BuildConfig.VERSION_NAME).handle("POST", "/mcp", mapOf("Authorization" to "Bearer ${token.secret}"), emptyMap(), body).body
        }
    }

}

/** The real SMS store and the «Enviar» proposal for the tools. */
class LiveData(private val context: Context) : SmsData {
    override val book = com.zirakusa.sms.AndroidBook(context)
    override fun propose(who: String, to: String, name: String, text: String) = com.zirakusa.sms.Notifier.proposal(context, who, to, name, text)
}
