package com.stark.jarvis
import android.app.*
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
class WakeWordService : Service() {
 override fun onCreate() {
  super.onCreate()
  val nm=getSystemService(NotificationManager::class.java)
  if(Build.VERSION.SDK_INT>=26) nm.createNotificationChannel(NotificationChannel("jarvis_mic","JARVIS microphone",NotificationManager.IMPORTANCE_LOW))
  val n=NotificationCompat.Builder(this,"jarvis_mic").setSmallIcon(android.R.drawable.ic_btn_speak_now)
   .setContentTitle("JARVIS microphone service").setContentText("Service scaffold active; wake-word detection is not installed.").setOngoing(true).build()
  startForeground(41,n)
 }
 override fun onBind(intent:Intent?):IBinder?=null
}
