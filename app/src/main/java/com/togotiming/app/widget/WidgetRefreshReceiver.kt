package com.togotiming.app.widget

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.togotiming.app.appContainer

/**
 * 应用被覆盖安装后，系统会发 MY_PACKAGE_REPLACED。
 * 旧的小部件 RemoteViews 不会自动重绘，这里触发一次刷新，
 * 让 W1 立即切换到新的计时逻辑（避免继续显示旧的负计时）。
 */
class WidgetRefreshReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_MY_PACKAGE_REPLACED) return
        Log.i("TimingWidget", "package replaced, refresh all widgets")
        val pending = goAsync()
        val app = context.applicationContext
        Thread {
            try {
                kotlinx.coroutines.runBlocking {
                    app.appContainer.widgetUpdater.updateAll()
                }
            } catch (e: Exception) {
                Log.e("TimingWidget", "refresh after update failed", e)
            } finally {
                pending.finish()
            }
        }.start()
    }
}
