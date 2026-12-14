package com.scandit.datacapture.core.internal.sdk.feedback;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import com.scandit.datacapture.core.common.feedback.Sound;
import com.scandit.datacapture.core.common.feedback.Vibration;
import com.scandit.datacapture.core.common.feedback.WaveFormVibration;
import com.scandit.datacapture.core.internal.sdk.AppAndroidEnvironment;
import com.scandit.datacapture.core.internal.sdk.extensions.SoundPoolExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes19.dex */
public final class b implements FeedbackEmitter {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HandlerThread f7048j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Handler f7049k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vibration f7050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Sound f7051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SoundPool f7054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AudioManager f7056g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Vibrator f7057h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7058i;

    static {
        HandlerThread handlerThread = new HandlerThread("thread-feedback");
        handlerThread.start();
        f7048j = handlerThread;
        f7049k = new Handler(handlerThread.getLooper());
    }

    public b(Vibration vibration, Sound sound, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7050a = vibration;
        this.f7051b = sound;
        Object systemService = context.getSystemService("audio");
        this.f7056g = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        Object systemService2 = context.getSystemService("vibrator_manager");
        VibratorManager vibratorManager = systemService2 instanceof VibratorManager ? (VibratorManager) systemService2 : null;
        this.f7057h = vibratorManager != null ? vibratorManager.getDefaultVibrator() : null;
        this.f7058i = context.getPackageManager().checkPermission("android.permission.VIBRATE", context.getPackageName());
    }

    public static void a() {
        Intrinsics.areEqual(Thread.currentThread(), f7048j);
    }

    public static final void a(b this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
        a();
        this$0.f7053d = true;
        this$0.c();
    }

    public static final void a(b this$0, SoundPool soundPool, SoundPool soundPool2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(this$0.f7054e, soundPool)) {
            this$0.f7052c = true;
            this$0.c();
        }
    }

    public static final void b(final b this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
        Sound sound = this$0.f7051b;
        a();
        if (this$0.f7052c) {
            return;
        }
        if (sound == null) {
            this$0.f7052c = true;
            return;
        }
        final SoundPool soundPoolBuild = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).build()).setMaxStreams(2).build();
        soundPoolBuild.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: com.scandit.datacapture.core.internal.sdk.feedback.b$$ExternalSyntheticLambda3
            @Override // android.media.SoundPool.OnLoadCompleteListener
            public final void onLoadComplete(SoundPool soundPool, int i2, int i3) {
                b.a(this.f$0, soundPoolBuild, soundPool, i2, i3);
            }
        });
        Intrinsics.checkNotNullExpressionValue(soundPoolBuild, "apply(...)");
        this$0.f7054e = soundPoolBuild;
        AppAndroidEnvironment.INSTANCE.getClass();
        this$0.f7055f = SoundPoolExtensionsKt.load(soundPoolBuild, AppAndroidEnvironment.getApplicationContext(), sound);
    }

    public static final void c(b this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
        a();
        SoundPool soundPool = this$0.f7054e;
        if (soundPool != null) {
            soundPool.setOnLoadCompleteListener(null);
        }
        SoundPool soundPool2 = this$0.f7054e;
        if (soundPool2 != null) {
            soundPool2.release();
        }
        this$0.f7054e = null;
        this$0.f7055f = 0;
        this$0.f7052c = false;
        this$0.f7053d = false;
    }

    public final void c() {
        SoundPool soundPool;
        Vibrator vibrator;
        VibrationEffect vibrationEffectCreateOneShot;
        if (this.f7053d && this.f7052c) {
            AudioManager audioManager = this.f7056g;
            Vibration vibration = this.f7050a;
            if (vibration != null && (vibrator = this.f7057h) != null && this.f7058i == 0 && (audioManager == null || audioManager.getRingerMode() != 0)) {
                long jM22788getInWholeMillisecondsimpl = Duration.m22788getInWholeMillisecondsimpl(vibration.f5865a.f7385a);
                int i2 = vibration.f5866b;
                WaveFormVibration waveFormVibration = vibration instanceof WaveFormVibration ? (WaveFormVibration) vibration : null;
                if (waveFormVibration != null) {
                    long[] jArr = waveFormVibration.f5867c;
                    int[] iArr = waveFormVibration.f5868d;
                    vibrationEffectCreateOneShot = iArr != null ? VibrationEffect.createWaveform(jArr, iArr, -1) : VibrationEffect.createWaveform(jArr, -1);
                } else {
                    vibrationEffectCreateOneShot = VibrationEffect.createOneShot(jM22788getInWholeMillisecondsimpl, i2);
                }
                vibrator.vibrate(vibrationEffectCreateOneShot);
            }
            if (this.f7055f != 0 && this.f7054e != null && audioManager != null && audioManager.getRingerMode() == 2 && (soundPool = this.f7054e) != null) {
                soundPool.play(this.f7055f, 1.0f, 1.0f, 1, 0, 1.0f);
            }
            this.f7053d = false;
        }
    }
}
