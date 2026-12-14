package com.amazon.rabbit.audio;

import a.Q$$ExternalSyntheticOutline0;
import android.content.Context;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import androidx.appcompat.widget.SuggestionsAdapter$$ExternalSyntheticOutline0;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.alert.notification.RabbitNotificationType;
import com.amazon.rabbit.platform.logging.LogExtensionsKt;
import com.amazon.rabbit.platform.logging.Logger;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.asn1.GMSSPrivateKey$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: RouteAssignmentAudioUtils.kt */
/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/audio/RouteAssignmentAudioUtilsImpl;", "Lcom/amazon/rabbit/audio/RouteAssignmentAudioUtils;", "<init>", "()V", "getNotificationSoundUri", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "setMaxNotificationVolume", "", "getExceptionNotificationSoundUri", "getSoundAndVibrationConfig", "Lkotlin/Pair;", "", "messageType", "", "playSoundAndVibration", "Landroid/media/Ringtone;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteAssignmentAudioUtilsImpl implements RouteAssignmentAudioUtils {
    public static final int $stable = 0;

    @Inject
    public RouteAssignmentAudioUtilsImpl() {
    }

    private static final String playSoundAndVibration$lambda$0(String str, Uri uri) {
        return Q$$ExternalSyntheticOutline0.m("[RouteAssignmentAudioUtils] Playing sound for ", str, " (uri=", uri.getLastPathSegment(), CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    private static final String playSoundAndVibration$lambda$1(String str) {
        return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("[RouteAssignmentAudioUtils] Vibrating with pattern for ", str);
    }

    private static final String playSoundAndVibration$lambda$2(Exception exc) {
        return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("[RouteAssignmentAudioUtils] Error while playing sound/vibration: ", exc.getMessage());
    }

    @Override // com.amazon.rabbit.audio.RouteAssignmentAudioUtils
    public Uri getExceptionNotificationSoundUri(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Uri.parse("android.resource://" + context.getPackageName() + "/raw/multiturn_route_exception_notification_extended");
    }

    @Override // com.amazon.rabbit.audio.RouteAssignmentAudioUtils
    public Uri getNotificationSoundUri(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Uri.parse("android.resource://" + context.getPackageName() + "/raw/multiturn_route_notification_extended");
    }

    @Override // com.amazon.rabbit.audio.RouteAssignmentAudioUtils
    public Pair<Uri, long[]> getSoundAndVibrationConfig(Context context, String messageType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        if (Intrinsics.areEqual(messageType, RabbitNotificationType.SESSION_BLOCKED.toString()) || Intrinsics.areEqual(messageType, RabbitNotificationType.WORK_OFFER_EXPIRED.toString())) {
            return new Pair<>(getExceptionNotificationSoundUri(context), RouteAssignmentAudioUtils.INSTANCE.getEXCEPTION_NOTIFICATION_VIBRATION_PATTERN());
        }
        return (Intrinsics.areEqual(messageType, RabbitNotificationType.WORK_OFFER.toString()) || Intrinsics.areEqual(messageType, RabbitNotificationType.ROUTE_READY.toString())) ? new Pair<>(getNotificationSoundUri(context), RouteAssignmentAudioUtils.INSTANCE.getSTANDARD_NOTIFICATION_VIBRATION_PATTERN()) : new Pair<>(RingtoneManager.getDefaultUri(2), RouteAssignmentAudioUtils.INSTANCE.getSTANDARD_NOTIFICATION_VIBRATION_PATTERN());
    }

    @Override // com.amazon.rabbit.audio.RouteAssignmentAudioUtils
    public Ringtone playSoundAndVibration(Context context, String messageType) {
        Ringtone ringtone;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        try {
            setMaxNotificationVolume(context);
            Pair<Uri, long[]> soundAndVibrationConfig = getSoundAndVibrationConfig(context, messageType);
            Uri uri = soundAndVibrationConfig.first;
            long[] jArr = soundAndVibrationConfig.second;
            ringtone = RingtoneManager.getRingtone(context, uri);
            if (ringtone != null) {
                try {
                    ringtone.play();
                } catch (Exception e2) {
                    e = e2;
                    Logger platformLogger = LogExtensionsKt.getPlatformLogger();
                    Intrinsics.checkNotNullExpressionValue("RouteAssignmentAudioUtilsImpl", "getSimpleName(...)");
                    GMSSPrivateKey$$ExternalSyntheticOutline0.m("[RA] ", playSoundAndVibration$lambda$2(e), platformLogger, "RouteAssignmentAudioUtilsImpl", null);
                    return ringtone;
                }
            }
            Logger platformLogger2 = LogExtensionsKt.getPlatformLogger();
            Intrinsics.checkNotNullExpressionValue("RouteAssignmentAudioUtilsImpl", "getSimpleName(...)");
            platformLogger2.i("RouteAssignmentAudioUtilsImpl", "[RA] " + ((Object) playSoundAndVibration$lambda$0(messageType, uri)), null);
            Object systemService = context.getSystemService("vibrator_manager");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
            Vibrator defaultVibrator = ((VibratorManager) systemService).getDefaultVibrator();
            Intrinsics.checkNotNullExpressionValue(defaultVibrator, "getDefaultVibrator(...)");
            if (defaultVibrator.hasVibrator()) {
                defaultVibrator.vibrate(VibrationEffect.createWaveform(jArr, -1));
                Logger platformLogger3 = LogExtensionsKt.getPlatformLogger();
                Intrinsics.checkNotNullExpressionValue("RouteAssignmentAudioUtilsImpl", "getSimpleName(...)");
                platformLogger3.i("RouteAssignmentAudioUtilsImpl", "[RA] " + ((Object) playSoundAndVibration$lambda$1(messageType)), null);
            }
            return ringtone;
        } catch (Exception e3) {
            e = e3;
            ringtone = null;
        }
    }

    @Override // com.amazon.rabbit.audio.RouteAssignmentAudioUtils
    public void setMaxNotificationVolume(Context context) {
        AudioManager audioManager = (AudioManager) SuggestionsAdapter$$ExternalSyntheticOutline0.m(context, "context", "audio", "null cannot be cast to non-null type android.media.AudioManager");
        audioManager.setStreamVolume(5, audioManager.getStreamMaxVolume(5), 0);
    }
}
