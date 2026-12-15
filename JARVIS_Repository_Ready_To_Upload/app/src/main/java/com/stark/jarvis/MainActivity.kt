package com.stark.jarvis

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import android.content.pm.PackageManager
import android.speech.tts.TextToSpeech
import java.util.Locale

class MainActivity : AppCompatActivity(), TextToSpeech.OnInitListener {
    private lateinit var status: TextView
    private lateinit var entry: EditText
    private lateinit var tts: TextToSpeech
    private val prefs by lazy { getSharedPreferences("jarvis", MODE_PRIVATE) }
    private val voice = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        if (r.resultCode == Activity.RESULT_OK) {
            val spoken = r.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
            if (!spoken.isNullOrBlank()) { entry.setText(spoken); respond(spoken) }
        }
    }
    private val picker = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let { status.text = "Selected file: $it" }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)
        val panel = LinearLayout(this).apply { orientation = 1; setPadding(22,36,22,20); setBackgroundColor(0xFF050B16.toInt()) }
        fun label(s:String, size:Float, color:Int) = TextView(this).apply { text=s; textSize=size; setTextColor(color); gravity=1 }
        panel.addView(label("J.A.R.V.I.S",30f,0xFF00D9FF.toInt()))
        panel.addView(label("STARK INDUSTRIES • PERSONAL AI",11f,0xFF80DFF2.toInt()))
        panel.addView(label("◎  ARC REACTOR  ◎",26f,0xFF00D9FF.toInt()))
        status = label("JARVIS online. Gemini API connection is not configured in this starter.",16f,0xFFEAFBFF.toInt())
        panel.addView(status, LinearLayout.LayoutParams(-1,0,1f))
        entry = EditText(this).apply { hint="Ask JARVIS"; setTextColor(-1); setHintTextColor(0xFF78909C.toInt()) }
        panel.addView(entry)
        fun button(s:String, f:()->Unit) { panel.addView(Button(this).apply { text=s; setOnClickListener { f() } }) }
        button("SEND") { respond(entry.text.toString()) }
        button("SPEAK") { listen() }
        button("FILES & MEDIA") { picker.launch(arrayOf("*/*")) }
        button("START MICROPHONE SERVICE") {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)==PackageManager.PERMISSION_GRANTED)
                ContextCompat.startForegroundService(this, Intent(this, WakeWordService::class.java))
            else ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.RECORD_AUDIO), 10)
        }
        button("SET DEFAULT ASSISTANT") { startActivity(Intent(android.provider.Settings.ACTION_VOICE_INPUT_SETTINGS)) }
        button("VOICE STUDIO") { status.text="Voice Studio placeholder. Consented voice cloning requires a provider and secure backend; it is not implemented here." }
        setContentView(panel)
        ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.RECORD_AUDIO, Manifest.permission.POST_NOTIFICATIONS), 10)
    }
    private fun listen() {
        val i=Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        try { voice.launch(i) } catch (_:Exception) { status.text="Speech recognition unavailable." }
    }
    private fun respond(s:String) {
        if(s.isBlank()) return
        val answer = when {
            s.contains("time",true) -> "The time is " + java.text.SimpleDateFormat("h:mm a",Locale.getDefault()).format(java.util.Date())
            s.startsWith("open ",true) -> "App launching by spoken name is not configured in this starter."
            else -> "I heard: $s. Gemini integration needs a backend/API configuration."
        }
        status.text="JARVIS: $answer"
        tts.speak(answer,TextToSpeech.QUEUE_FLUSH,null,"jarvis")
    }
    override fun onInit(statusCode:Int) { if(statusCode==TextToSpeech.SUCCESS) tts.language=Locale.getDefault() }
    override fun onDestroy() { tts.shutdown(); super.onDestroy() }
}
