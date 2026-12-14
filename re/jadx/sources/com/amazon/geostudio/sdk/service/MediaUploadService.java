package com.amazon.geostudio.sdk.service;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.app.ServiceCompat;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaUploadService.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0003¨\u0006\u0015"}, d2 = {"Lcom/amazon/geostudio/sdk/service/MediaUploadService;", "Landroid/app/Service;", "<init>", "()V", "", "ensureNotificationChannel", "Landroid/app/Notification;", "buildNotification", "()Landroid/app/Notification;", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "onDestroy", "Companion", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MediaUploadService extends Service {
    private static final String CHANNEL_ID = "geostudio_media_upload";
    private static final String CHANNEL_NAME = "GeoStudio Photo Upload";
    private static final int NOTIFICATION_ID = 1002;
    private static final String TAG = "MediaUploadService";
    private static int holds;
    private static boolean running;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Object lock = new Object();

    /* JADX INFO: compiled from: MediaUploadService.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/geostudio/sdk/service/MediaUploadService$Companion;", "", "<init>", "()V", "TAG", "", "CHANNEL_ID", "CHANNEL_NAME", "NOTIFICATION_ID", "", "lock", "holds", "running", "", "acquire", "", "context", "Landroid/content/Context;", "clearRunning", "release", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void clearRunning() {
            synchronized (MediaUploadService.lock) {
                MediaUploadService.running = false;
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void acquire(Context context) {
            Object objM21538constructorimpl;
            Intrinsics.checkNotNullParameter(context, "context");
            synchronized (MediaUploadService.lock) {
                try {
                    MediaUploadService.holds++;
                    if (MediaUploadService.running) {
                        return;
                    }
                    try {
                        Result.Companion companion = Result.Companion;
                        ContextCompat.startForegroundService(context, new Intent(context, (Class<?>) MediaUploadService.class));
                        objM21538constructorimpl = Result.m21538constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM21541exceptionOrNullimpl = Result.m21541exceptionOrNullimpl(objM21538constructorimpl);
                    if (thM21541exceptionOrNullimpl != null) {
                        Log.w(MediaUploadService.TAG, "media upload foreground service could not start", thM21541exceptionOrNullimpl);
                    }
                    MediaUploadService.running = Result.m21545isSuccessimpl(objM21538constructorimpl);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void release(Context context) {
            Object objM21538constructorimpl;
            Intrinsics.checkNotNullParameter(context, "context");
            synchronized (MediaUploadService.lock) {
                try {
                    if (MediaUploadService.holds > 0) {
                        MediaUploadService.holds--;
                    }
                    if (MediaUploadService.holds == 0 && MediaUploadService.running) {
                        MediaUploadService.running = false;
                        try {
                            Result.Companion companion = Result.Companion;
                            objM21538constructorimpl = Result.m21538constructorimpl(Boolean.valueOf(context.stopService(new Intent(context, (Class<?>) MediaUploadService.class))));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable thM21541exceptionOrNullimpl = Result.m21541exceptionOrNullimpl(objM21538constructorimpl);
                        if (thM21541exceptionOrNullimpl != null) {
                            Log.w(MediaUploadService.TAG, "media upload foreground service could not stop", thM21541exceptionOrNullimpl);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private final Notification buildNotification() {
        Notification notificationBuild = new NotificationCompat.Builder(this, CHANNEL_ID).setContentTitle("GeoStudio").setContentText("Uploading photos").setSmallIcon(R.drawable.ic_dialog_info).setPriority(-1).setOngoing(true).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    private final void ensureNotificationChannel() {
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null && notificationManager.getNotificationChannel(CHANNEL_ID) == null) {
            NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, 2);
            notificationChannel.setDescription("Keeps photo uploads running while the app is in the background");
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        INSTANCE.clearRunning();
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Object objM21538constructorimpl;
        Object objM21538constructorimpl2;
        try {
            Result.Companion companion = Result.Companion;
            ensureNotificationChannel();
            ServiceCompat.startForeground(this, 1002, buildNotification(), Build.VERSION.SDK_INT >= 34 ? 1 : 0);
            objM21538constructorimpl = Result.m21538constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM21541exceptionOrNullimpl = Result.m21541exceptionOrNullimpl(objM21538constructorimpl);
        if (thM21541exceptionOrNullimpl != null) {
            Log.w(TAG, "startForeground failed; upload proceeds without the foreground hold", thM21541exceptionOrNullimpl);
        }
        if (Result.m21545isSuccessimpl(objM21538constructorimpl)) {
            return 2;
        }
        try {
            ServiceCompat.stopForeground(this, 1);
            stopSelf(startId);
            objM21538constructorimpl2 = Result.m21538constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            objM21538constructorimpl2 = Result.m21538constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM21541exceptionOrNullimpl2 = Result.m21541exceptionOrNullimpl(objM21538constructorimpl2);
        if (thM21541exceptionOrNullimpl2 == null) {
            return 2;
        }
        Log.w(TAG, "media upload foreground service stop failed", thM21541exceptionOrNullimpl2);
        return 2;
    }
}
