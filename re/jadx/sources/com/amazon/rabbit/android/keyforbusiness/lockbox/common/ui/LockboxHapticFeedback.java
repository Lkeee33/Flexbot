package com.amazon.rabbit.android.keyforbusiness.lockbox.common.ui;

import android.app.Application;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.media3.common.MimeTypes;
import com.amazon.lastmile.logger.LogExtensionsKt;
import com.amazon.lastmile.logger.LogLevel;
import com.amazon.lastmile.logger.Logger;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockboxHapticFeedback.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/ui/LockboxHapticFeedback;", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "signalAutoLock", "", "Companion", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LockboxHapticFeedback {
    private static final int DO_NOT_REPEAT = -1;
    private static final long VIBRATION_DURATION_MS = 100;
    private static final long VIBRATION_GAP_MS = 50;
    private final Application application;
    public static final int $stable = 8;

    @Inject
    public LockboxHapticFeedback(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
    }

    public final void signalAutoLock() {
        VibratorManager vibratorManager = (VibratorManager) ContextCompat.getSystemService(this.application, VibratorManager.class);
        Vibrator defaultVibrator = vibratorManager != null ? vibratorManager.getDefaultVibrator() : null;
        if (defaultVibrator != null) {
            try {
                defaultVibrator.vibrate(VibrationEffect.createWaveform(new long[]{0, 100, 50, 100}, -1));
            } catch (IllegalArgumentException e2) {
                String logger = LogExtensionsKt.getLogger(this);
                LogLevel logLevel = LogLevel.ERROR;
                int level = logLevel.getLevel();
                Logger.Companion companion = Logger.INSTANCE;
                if (level >= companion.getMinLevel().getLevel()) {
                    companion.getLoggingStrategy().logMessage(logLevel, logger, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Invalid vibration parameters, ", e2.getMessage()), null);
                }
            } catch (SecurityException e3) {
                String logger2 = LogExtensionsKt.getLogger(this);
                LogLevel logLevel2 = LogLevel.ERROR;
                int level2 = logLevel2.getLevel();
                Logger.Companion companion2 = Logger.INSTANCE;
                if (level2 >= companion2.getMinLevel().getLevel()) {
                    companion2.getLoggingStrategy().logMessage(logLevel2, logger2, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Missing vibration permission, ", e3.getMessage()), null);
                }
            }
        }
    }
}
