package com.doubleb.kakaobot

import android.app.Application

class KakaoTalkAutoBotApplication : Application() {
    override fun onCreate() {
        AppSettings.applySavedThemeMode(this)
        super.onCreate()
    }
}
