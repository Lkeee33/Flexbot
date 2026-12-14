package com.amazon.rabbit.android.motivation.data;

import a.L$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.motivation.data.model.MotivationalScreenType;
import com.amazon.rabbit.platform.logging.LogExtensionsKt;
import com.amazon.rabbit.platform.logging.Logger;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterMotivationPreferencesHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nJ \u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u000eH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/motivation/data/TransporterMotivationPreferencesHelper;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "isMotivationScreenShown", "", "screenType", "Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;", "setMotivationScreenShown", "", "isContentShown", "setContentRecomputeId", TransporterMotivationStateMachineProvider.RECOMPUTE_ID, "", "sessionId", "removeContentRecomputeId", "getContentRecomputeId", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TransporterMotivationPreferencesHelper implements RabbitPreferences {
    private static final String KEY_RECOMPUTE_ID_PREFIX = "recompute_id_";
    private static final String KEY_SCREEN_SHOWN_PREFIX = "screen_shown_";
    private static final String PREFERENCES_FILE_NAME = "TransporterMotivationPreferencesFile";
    private final SharedPreferences sharedPreferences;

    @Inject
    public TransporterMotivationPreferencesHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sharedPreferences = context.getSharedPreferences(PREFERENCES_FILE_NAME, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    public String getContentRecomputeId(MotivationalScreenType screenType, String sessionId) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return this.sharedPreferences.getString(Camera2CameraImpl$$ExternalSyntheticOutline1.m(KEY_RECOMPUTE_ID_PREFIX, screenType.name(), "_", sessionId), null);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public final boolean isMotivationScreenShown(MotivationalScreenType screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        return this.sharedPreferences.getBoolean(KEY_SCREEN_SHOWN_PREFIX + screenType.name(), false);
    }

    public void removeContentRecomputeId(MotivationalScreenType screenType, String sessionId) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Logger platformLogger = LogExtensionsKt.getPlatformLogger();
        Intrinsics.checkNotNullExpressionValue("TransporterMotivationPreferencesHelper", "getSimpleName(...)");
        platformLogger.i("TransporterMotivationPreferencesHelper", Camera2CameraImpl$$ExternalSyntheticOutline1.m("Removing recomputeId value for ", screenType.name(), " for session ", sessionId), null);
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.remove(KEY_RECOMPUTE_ID_PREFIX + screenType.name() + "_" + sessionId);
        editorEdit.apply();
    }

    public void setContentRecomputeId(MotivationalScreenType screenType, String recomputeId, String sessionId) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(recomputeId, "recomputeId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Logger platformLogger = LogExtensionsKt.getPlatformLogger();
        Intrinsics.checkNotNullExpressionValue("TransporterMotivationPreferencesHelper", "getSimpleName(...)");
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Setting recomputeId value for ", screenType.name(), " to ", recomputeId, " for session ");
        sbM.append(sessionId);
        platformLogger.i("TransporterMotivationPreferencesHelper", sbM.toString(), null);
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(Camera2CameraImpl$$ExternalSyntheticOutline1.m(KEY_RECOMPUTE_ID_PREFIX, screenType.name(), "_", sessionId), recomputeId);
        editorEdit.apply();
    }

    public final void setMotivationScreenShown(MotivationalScreenType screenType, boolean isContentShown) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Logger platformLogger = LogExtensionsKt.getPlatformLogger();
        Intrinsics.checkNotNullExpressionValue("TransporterMotivationPreferencesHelper", "getSimpleName(...)");
        platformLogger.i("TransporterMotivationPreferencesHelper", L$$ExternalSyntheticOutline0.m("Setting screen shown value for ", screenType.name(), " to ", isContentShown), null);
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean(KEY_SCREEN_SHOWN_PREFIX + screenType.name(), isContentShown);
        editorEdit.apply();
    }
}
