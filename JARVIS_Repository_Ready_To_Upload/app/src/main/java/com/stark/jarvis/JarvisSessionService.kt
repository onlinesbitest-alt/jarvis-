package com.stark.jarvis
import android.service.voice.VoiceInteractionSession
import android.service.voice.VoiceInteractionSessionService
class JarvisSessionService : VoiceInteractionSessionService() {
 override fun onNewSession(args: android.os.Bundle?): VoiceInteractionSession = VoiceInteractionSession(this)
}
