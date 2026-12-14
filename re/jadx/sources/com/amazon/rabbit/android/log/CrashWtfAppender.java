package com.amazon.rabbit.android.log;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;

/* JADX INFO: compiled from: CrashWtfAppender.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/log/CrashWtfAppender;", "Lcom/amazon/rabbit/android/log/Appender;", "<init>", "()V", "log", "", "tag", "", NotificationCompat.CATEGORY_MESSAGE, "tr", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CrashWtfAppender implements Appender {
    public static final int $stable = 0;

    @Override // com.amazon.rabbit.android.log.Appender
    public void log(String tag, String msg) {
        if (RLog.shouldCrashOnWTF()) {
            throw new WtfException("WTF! Unexpected state occurred. This is a crash because you are using a debug build. Please create an issue to track this if one does not already exist. If this crash is blocking you, you can temporarily set CRASH_ON_WTF = \"false\" in app/build.gradle or disable Crash On WTF in hamburger menu", new IllegalStateException(msg));
        }
        RLog.e(tag, "WTF! Unexpected state occurred. This is a crash because you are using a debug build. Please create an issue to track this if one does not already exist. If this crash is blocking you, you can temporarily set CRASH_ON_WTF = \"false\" in app/build.gradle or disable Crash On WTF in hamburger menu" + new IllegalStateException(msg));
    }

    @Override // com.amazon.rabbit.android.log.Appender
    public void log(String tag, String msg, Throwable tr) {
        if (RLog.shouldCrashOnWTF()) {
            throw new WtfException("WTF! Unexpected state occurred. This is a crash because you are using a debug build. Please create an issue to track this if one does not already exist. If this crash is blocking you, you can temporarily set CRASH_ON_WTF = \"false\" in app/build.gradle or disable Crash On WTF in hamburger menu", new IllegalStateException(msg, tr));
        }
        RLog.e(tag, "WTF! Unexpected state occurred. This is a crash because you are using a debug build. Please create an issue to track this if one does not already exist. If this crash is blocking you, you can temporarily set CRASH_ON_WTF = \"false\" in app/build.gradle or disable Crash On WTF in hamburger menu" + new IllegalStateException(msg, tr));
    }

    @Override // com.amazon.rabbit.android.log.Appender
    public void log(String tag, Throwable tr) {
        if (RLog.shouldCrashOnWTF()) {
            throw new WtfException("WTF! Unexpected state occurred. This is a crash because you are using a debug build. Please create an issue to track this if one does not already exist. If this crash is blocking you, you can temporarily set CRASH_ON_WTF = \"false\" in app/build.gradle or disable Crash On WTF in hamburger menu", new IllegalStateException(tr));
        }
        RLog.e(tag, "WTF! Unexpected state occurred. This is a crash because you are using a debug build. Please create an issue to track this if one does not already exist. If this crash is blocking you, you can temporarily set CRASH_ON_WTF = \"false\" in app/build.gradle or disable Crash On WTF in hamburger menu" + new IllegalStateException(tr));
    }
}
