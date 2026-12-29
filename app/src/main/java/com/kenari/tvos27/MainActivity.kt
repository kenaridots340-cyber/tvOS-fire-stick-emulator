package com.kenari.tvos27
import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.view.KeyEvent
import android.view.View
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import org.json.JSONObject

class MainActivity : Activity() {
 private lateinit var web: WebView
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  window.decorView.systemUiVisibility = (View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or View.SYSTEM_UI_FLAG_LAYOUT_STABLE)
  web=WebView(this); web.isFocusable=true; web.isFocusableInTouchMode=true
  web.settings.javaScriptEnabled=true; web.settings.domStorageEnabled=true
  web.addJavascriptInterface(Bridge(),"TvBridge")
  web.webViewClient=WebViewClient()
  setContentView(web); web.loadUrl("file:///android_asset/index.html")
 }
 inner class Bridge {
  @JavascriptInterface fun launchPackage(pkg:String):Boolean {
   return try { val i=packageManager.getLaunchIntentForPackage(pkg) ?: return false; runOnUiThread { try { startActivity(i) } catch (_:Exception){} }; true } catch (_:Exception){false}
  }
 }
 override fun onKeyDown(code:Int,event:KeyEvent?):Boolean {
  if(!::web.isInitialized) return super.onKeyDown(code,event)
  val key=when(code){
   KeyEvent.KEYCODE_DPAD_LEFT->"ArrowLeft"; KeyEvent.KEYCODE_DPAD_RIGHT->"ArrowRight"
   KeyEvent.KEYCODE_DPAD_UP->"ArrowUp"; KeyEvent.KEYCODE_DPAD_DOWN->"ArrowDown"
   KeyEvent.KEYCODE_DPAD_CENTER,KeyEvent.KEYCODE_ENTER->"Enter"
   KeyEvent.KEYCODE_BACK->"Escape"; KeyEvent.KEYCODE_MENU->"ContextMenu"
   else->null
  }
  if(key!=null){web.evaluateJavascript("document.dispatchEvent(new KeyboardEvent('keydown',{key:"+JSONObject.quote(key)+",bubbles:true,cancelable:true}));",null);return true}
  return super.onKeyDown(code,event)
 }
 override fun onDestroy(){if(::web.isInitialized)web.destroy();super.onDestroy()}
}
