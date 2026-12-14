package com.bugsnag.android.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.MimeTypes;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: ForegroundDetector.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001=B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0000X\u0081T¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0004R\u001a\u0010\u0015\u001a\u00020\u00148\u0000X\u0081T¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0017\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R0\u0010\u001c\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001a0\u0019j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001a`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0016R\u0016\u0010$\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0016R\u0016\u0010%\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010\u0012\u001a\u0004\b(\u0010)R(\u0010*\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b*\u0010&\u0012\u0004\b/\u0010\u0004\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R0\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020\f8\u0006@AX\u0087\u000e¢\u0006\u0018\n\u0004\b1\u0010&\u0012\u0004\b3\u0010\u0004\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R(\u00104\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b4\u0010\u0012\u0012\u0004\b8\u0010\u0004\u001a\u0004\b5\u0010)\"\u0004\b6\u00107R(\u00109\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b9\u0010\u0012\u0012\u0004\b<\u0010\u0004\u001a\u0004\b:\u0010)\"\u0004\b;\u00107¨\u0006>"}, d2 = {"Lcom/bugsnag/android/internal/ForegroundDetector;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroid/os/Handler$Callback;", "<init>", "()V", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "", "registerOn", "(Landroid/app/Application;)V", "Lcom/bugsnag/android/internal/ForegroundDetector$OnActivityCallback;", DeeplinkManagerKt.VALID_HOST, "", "notifyCurrentState", "registerActivityCallbacks", "(Lcom/bugsnag/android/internal/ForegroundDetector$OnActivityCallback;Z)V", "", "BACKGROUND_TIMEOUT_MS", "J", "getBACKGROUND_TIMEOUT_MS$bugsnag_android_core_release$annotations", "", "MSG_SEND_BACKGROUND", "I", "getMSG_SEND_BACKGROUND$bugsnag_android_core_release$annotations", "INT_MASK", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Lkotlin/collections/ArrayList;", "listeners", "Ljava/util/ArrayList;", "Landroid/os/Handler;", "mainThreadHandler", "Landroid/os/Handler;", "observedApplication", "Landroid/app/Application;", "activityInstanceCount", "startedActivityCount", "waitingForActivityRestart", "Z", "startupTime", "getStartupTime$bugsnag_android_core_release", "()J", "backgroundSent", "getBackgroundSent$bugsnag_android_core_release", "()Z", "setBackgroundSent$bugsnag_android_core_release", "(Z)V", "getBackgroundSent$bugsnag_android_core_release$annotations", "<set-?>", "isInForeground", "setInForeground$bugsnag_android_core_release", "isInForeground$annotations", "lastExitedForegroundMs", "getLastExitedForegroundMs", "setLastExitedForegroundMs", "(J)V", "getLastExitedForegroundMs$annotations", "lastEnteredForegroundMs", "getLastEnteredForegroundMs", "setLastEnteredForegroundMs", "getLastEnteredForegroundMs$annotations", "OnActivityCallback", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ForegroundDetector implements Application.ActivityLifecycleCallbacks, Handler.Callback {
    public static final long BACKGROUND_TIMEOUT_MS = 700;
    public static final ForegroundDetector INSTANCE;
    private static final long INT_MASK = 4294967295L;
    public static final int MSG_SEND_BACKGROUND = 1;
    private static int activityInstanceCount;
    private static boolean backgroundSent;
    private static boolean isInForeground;
    private static volatile long lastEnteredForegroundMs;
    private static volatile long lastExitedForegroundMs;
    private static final ArrayList<WeakReference<OnActivityCallback>> listeners;
    private static final Handler mainThreadHandler;
    private static Application observedApplication;
    private static int startedActivityCount;
    private static final long startupTime;
    private static boolean waitingForActivityRestart;

    /* JADX INFO: compiled from: ForegroundDetector.kt */
    public interface OnActivityCallback {
        void onActivityStarted(Activity activity);

        void onActivityStopped(Activity activity);

        void onForegroundStatus(long j2, boolean z2);
    }

    static {
        ForegroundDetector foregroundDetector = new ForegroundDetector();
        INSTANCE = foregroundDetector;
        listeners = new ArrayList<>();
        mainThreadHandler = new Handler(Looper.getMainLooper(), foregroundDetector);
        startupTime = Process.getStartElapsedRealtime();
        backgroundSent = true;
    }

    private ForegroundDetector() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getBACKGROUND_TIMEOUT_MS$bugsnag_android_core_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getBackgroundSent$bugsnag_android_core_release$annotations() {
    }

    public static final long getLastEnteredForegroundMs() {
        return lastEnteredForegroundMs;
    }

    @JvmStatic
    public static /* synthetic */ void getLastEnteredForegroundMs$annotations() {
    }

    public static final long getLastExitedForegroundMs() {
        return lastExitedForegroundMs;
    }

    @JvmStatic
    public static /* synthetic */ void getLastExitedForegroundMs$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getMSG_SEND_BACKGROUND$bugsnag_android_core_release$annotations() {
    }

    public static final boolean isInForeground() {
        return isInForeground;
    }

    @JvmStatic
    public static /* synthetic */ void isInForeground$annotations() {
    }

    @JvmStatic
    public static final void registerActivityCallbacks(OnActivityCallback onActivityCallback) {
        registerActivityCallbacks$default(onActivityCallback, false, 2, null);
    }

    @JvmStatic
    public static final void registerActivityCallbacks(OnActivityCallback callbacks, boolean notifyCurrentState) {
        ArrayList<WeakReference<OnActivityCallback>> arrayList = listeners;
        synchronized (arrayList) {
            arrayList.add(new WeakReference<>(callbacks));
        }
        if (notifyCurrentState) {
            boolean z2 = isInForeground;
            callbacks.onForegroundStatus(z2 ? lastEnteredForegroundMs : lastExitedForegroundMs, z2);
        }
    }

    public static /* synthetic */ void registerActivityCallbacks$default(OnActivityCallback onActivityCallback, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        registerActivityCallbacks(onActivityCallback, z2);
    }

    @JvmStatic
    public static final void registerOn(Application application) {
        Application application2 = observedApplication;
        if (application == application2) {
            return;
        }
        if (application2 != null) {
            application2.unregisterActivityLifecycleCallbacks(INSTANCE);
        }
        observedApplication = application;
        application.registerActivityLifecycleCallbacks(INSTANCE);
    }

    public static final void setLastEnteredForegroundMs(long j2) {
        lastEnteredForegroundMs = j2;
    }

    public static final void setLastExitedForegroundMs(long j2) {
        lastExitedForegroundMs = j2;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        waitingForActivityRestart = false;
        if (!backgroundSent) {
            isInForeground = false;
            backgroundSent = true;
            long j2 = ((long) message.arg2) | (((long) message.arg1) << 32);
            ArrayList<WeakReference<OnActivityCallback>> arrayList = listeners;
            synchronized (arrayList) {
                try {
                    if (!arrayList.isEmpty()) {
                        try {
                            Iterator<WeakReference<OnActivityCallback>> it = arrayList.iterator();
                            while (it.hasNext()) {
                                OnActivityCallback onActivityCallback = it.next().get();
                                if (onActivityCallback == null) {
                                    it.remove();
                                } else {
                                    onActivityCallback.onForegroundStatus(j2, false);
                                }
                            }
                        } catch (Exception unused) {
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            lastExitedForegroundMs = j2;
        }
        return true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activityInstanceCount++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activityInstanceCount = Math.max(0, activityInstanceCount - 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostStarted(Activity activity) {
        ArrayList<WeakReference<OnActivityCallback>> arrayList = listeners;
        synchronized (arrayList) {
            try {
                if (arrayList.isEmpty()) {
                    return;
                }
                try {
                    Iterator<WeakReference<OnActivityCallback>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        OnActivityCallback onActivityCallback = it.next().get();
                        if (onActivityCallback == null) {
                            it.remove();
                        } else {
                            onActivityCallback.onActivityStarted(activity);
                        }
                    }
                } catch (Exception unused) {
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostStopped(Activity activity) {
        ArrayList<WeakReference<OnActivityCallback>> arrayList = listeners;
        synchronized (arrayList) {
            try {
                if (arrayList.isEmpty()) {
                    return;
                }
                try {
                    Iterator<WeakReference<OnActivityCallback>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        OnActivityCallback onActivityCallback = it.next().get();
                        if (onActivityCallback == null) {
                            it.remove();
                        } else {
                            onActivityCallback.onActivityStopped(activity);
                        }
                    }
                } catch (Exception unused) {
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (startedActivityCount == 0 && !waitingForActivityRestart) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ArrayList<WeakReference<OnActivityCallback>> arrayList = listeners;
            synchronized (arrayList) {
                try {
                    if (!arrayList.isEmpty()) {
                        try {
                            Iterator<WeakReference<OnActivityCallback>> it = arrayList.iterator();
                            while (it.hasNext()) {
                                OnActivityCallback onActivityCallback = it.next().get();
                                if (onActivityCallback == null) {
                                    it.remove();
                                } else {
                                    onActivityCallback.onForegroundStatus(jElapsedRealtime, true);
                                }
                            }
                        } catch (Exception unused) {
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            lastEnteredForegroundMs = jElapsedRealtime;
        }
        startedActivityCount++;
        mainThreadHandler.removeMessages(1);
        isInForeground = true;
        waitingForActivityRestart = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int iMax = Math.max(0, startedActivityCount - 1);
        startedActivityCount = iMax;
        if (iMax == 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (activity.isChangingConfigurations()) {
                waitingForActivityRestart = true;
                Handler handler = mainThreadHandler;
                Message messageObtainMessage = handler.obtainMessage(1);
                messageObtainMessage.arg1 = (int) ((jElapsedRealtime >>> 32) & 4294967295L);
                messageObtainMessage.arg2 = (int) (jElapsedRealtime & 4294967295L);
                handler.sendMessageDelayed(messageObtainMessage, 700L);
                return;
            }
            ArrayList<WeakReference<OnActivityCallback>> arrayList = listeners;
            synchronized (arrayList) {
                try {
                    if (!arrayList.isEmpty()) {
                        try {
                            Iterator<WeakReference<OnActivityCallback>> it = arrayList.iterator();
                            while (it.hasNext()) {
                                OnActivityCallback onActivityCallback = it.next().get();
                                if (onActivityCallback == null) {
                                    it.remove();
                                } else {
                                    onActivityCallback.onForegroundStatus(jElapsedRealtime, false);
                                }
                            }
                        } catch (Exception unused) {
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            isInForeground = false;
            lastExitedForegroundMs = jElapsedRealtime;
        }
    }
}
