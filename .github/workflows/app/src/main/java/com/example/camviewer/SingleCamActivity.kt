package com.example.camviewer
import android.os.Bundle
import android.os.Message
import android.view.SurfaceView
import android.view.WindowManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.lib.FunSDK
import com.lib.IFunSDKResult
import com.lib.MsgContent
import com.lib.SDKCONST
class SingleCamActivity : AppCompatActivity(), IFunSDKResult {
 private lateinit var surfaceView: SurfaceView
 private var userId: Int = 0
 private var playHandle: Int = 0
 // ВПИШИТЕ ПОЛНЫЕ ДАННЫЕ СО СКРИНШОТА "ОБ УСТРОЙСТВЕ"
 private val deviceSn = "47a9fdd41b2bXXXXkyb5" // Полный 16-значный серийный номер
 private val deviceUser = "yXXp" // Полное имя для входа
 private val devicePass = "AuXXXX69" // Полный пароль устройства
 private val channel = 0 // 0 = 1-й канал регистратора
 override fun onCreate(savedInstanceState: Bundle?) {
 super.onCreate(savedInstanceState)
 window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
 surfaceView = SurfaceView(this)
 setContentView(surfaceView)
 userId = FunSDK.GetId(userId, this)
 FunSDK.DevSetLocalPwd(deviceSn, deviceUser, devicePass)
 // SDKCONST.StreamType.Extra — доп. поток (быстрее), Main — высокое качество (HD)
 playHandle = FunSDK.MediaRealPlay(
 userId,
 deviceSn,
 channel,
 SDKCONST.StreamType.Extra,
 surfaceView,
 0
 )
 }
 override fun OnFunSDKResult(msg: Message, ex: MsgContent): Int {
 if (msg.arg1 < 0) {
1.
 runOnUiThread {
 Toast.makeText(this, "Ошибка подключения: ${msg.arg1}", Toast.LENGTH_LONG).show()
 }
 }
 return 0
 }
 override fun onDestroy() {
 super.onDestroy()
 if (playHandle != 0) {
 FunSDK.MediaStop(playHandle, 0)
 }
 }
}
