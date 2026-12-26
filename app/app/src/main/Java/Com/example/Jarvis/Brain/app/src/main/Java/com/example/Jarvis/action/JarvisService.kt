import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.example.jarvis.action.ActionService
import com.example.jarvis.voice.VoiceService

class JarvisService : Service() {

    private lateinit var voiceService: VoiceService
    private lateinit var actionService: ActionService

    override fun onCreate() {
        super.onCreate()
        voiceService = VoiceService(this)
        actionService = ActionService(this)
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return START_STICKY
    }
}
