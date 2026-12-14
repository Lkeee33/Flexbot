package com.amazon.rabbit.android.shared.util;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScreenBrightnessUtil.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u000f\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0012\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/shared/util/ScreenBrightnessUtil;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "INVALID_BRIGHTNESS", "", "MAX_BRIGHTNESS", "previousBrightness", "setScreenBrightnessToMax", "", "window", "Landroid/view/Window;", "restoreScreenBrightness", "getCurrentBrightness", "context", "Landroid/content/Context;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScreenBrightnessUtil {
    private static final float INVALID_BRIGHTNESS = -1.0f;
    private static final float MAX_BRIGHTNESS = 1.0f;
    public static final ScreenBrightnessUtil INSTANCE = new ScreenBrightnessUtil();
    private static final String TAG = "ScreenBrightnessUtil";
    private static float previousBrightness = -1.0f;
    public static final int $stable = 8;

    private ScreenBrightnessUtil() {
    }

    private final float getCurrentBrightness(Context context) {
        ContentResolver contentResolver;
        if (context != null) {
            try {
                contentResolver = context.getContentResolver();
            } catch (Settings.SettingNotFoundException e2) {
                RLog.e(TAG, "Error while getting screen brightness", e2);
                return -1.0f;
            }
        } else {
            contentResolver = null;
        }
        return Settings.System.getInt(contentResolver, "screen_brightness") / 255;
    }

    public final void restoreScreenBrightness(Window window) {
        if (previousBrightness > -1.0f) {
            WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
            if (attributes != null) {
                attributes.screenBrightness = previousBrightness;
            }
            if (window != null) {
                window.setAttributes(attributes);
            }
            previousBrightness = -1.0f;
        }
    }

    public final void setScreenBrightnessToMax(Window window) {
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        previousBrightness = getCurrentBrightness(window != null ? window.getContext() : null);
        if (attributes != null) {
            attributes.screenBrightness = 1.0f;
        }
        if (window != null) {
            window.setAttributes(attributes);
        }
    }
}
