package com.amazon.rabbit.audio;

import android.content.Context;
import android.media.Ringtone;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* JADX INFO: compiled from: RouteAssignmentAudioUtils.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J$\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/audio/RouteAssignmentAudioUtils;", "", "getNotificationSoundUri", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "setMaxNotificationVolume", "", "getExceptionNotificationSoundUri", "getSoundAndVibrationConfig", "Lkotlin/Pair;", "", "messageType", "", "playSoundAndVibration", "Landroid/media/Ringtone;", "Companion", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteAssignmentAudioUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: RouteAssignmentAudioUtils.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/audio/RouteAssignmentAudioUtils$Companion;", "", "<init>", "()V", "VIBRATION_DURATION", "", "STANDARD_NOTIFICATION_VIBRATION_PATTERN", "", "getSTANDARD_NOTIFICATION_VIBRATION_PATTERN", "()[J", "EXCEPTION_NOTIFICATION_VIBRATION_PATTERN", "getEXCEPTION_NOTIFICATION_VIBRATION_PATTERN", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final long[] EXCEPTION_NOTIFICATION_VIBRATION_PATTERN;
        private static final long[] STANDARD_NOTIFICATION_VIBRATION_PATTERN;
        private static final long VIBRATION_DURATION = 250;

        static {
            long[] jArr = {0};
            long[] jArr2 = new long[10];
            for (int i2 = 0; i2 < 10; i2++) {
                jArr2[i2] = 250;
            }
            STANDARD_NOTIFICATION_VIBRATION_PATTERN = ArraysKt___ArraysJvmKt.plus(jArr, jArr2);
            EXCEPTION_NOTIFICATION_VIBRATION_PATTERN = new long[]{0, 500, 250, 250};
        }

        private Companion() {
        }

        public final long[] getEXCEPTION_NOTIFICATION_VIBRATION_PATTERN() {
            return EXCEPTION_NOTIFICATION_VIBRATION_PATTERN;
        }

        public final long[] getSTANDARD_NOTIFICATION_VIBRATION_PATTERN() {
            return STANDARD_NOTIFICATION_VIBRATION_PATTERN;
        }
    }

    Uri getExceptionNotificationSoundUri(Context context);

    Uri getNotificationSoundUri(Context context);

    Pair<Uri, long[]> getSoundAndVibrationConfig(Context context, String messageType);

    Ringtone playSoundAndVibration(Context context, String messageType);

    void setMaxNotificationVolume(Context context);
}
