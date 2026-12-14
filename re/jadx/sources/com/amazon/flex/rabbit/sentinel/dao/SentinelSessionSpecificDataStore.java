package com.amazon.flex.rabbit.sentinel.dao;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import androidx.room.InvalidationTracker$Companion$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelSessionSpecificDataStore.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fJ\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/dao/SentinelSessionSpecificDataStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "tag", "", "kotlin.jvm.PlatformType", "sharedPreferences", "Landroid/content/SharedPreferences;", SentinelSessionSpecificDataStore.WAS_SENTINEL_COMPLETED_FOR_SESSION, "", "sessionId", "setWasSentinelCompletedForSession", "", "wasSentinelTriggeredForSession", "storeSessionId", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class SentinelSessionSpecificDataStore implements RabbitPreferences {
    public static final String SENTINEL_SESSION_ID = "SentinelSessionId";
    public static final String WAS_SENTINEL_COMPLETED_FOR_SESSION = "wasSentinelCompletedForSession";
    private final SharedPreferences sharedPreferences;
    private final String tag;
    public static final int $stable = 8;

    @Inject
    public SentinelSessionSpecificDataStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.tag = "SentinelSessionSpecificDataStore";
        this.sharedPreferences = context.getSharedPreferences("SentinelSessionSpecificDataStore", 0);
    }

    private final void storeSessionId(String sessionId) {
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.sharedPreferences, SENTINEL_SESSION_ID, sessionId);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public final void setWasSentinelCompletedForSession(boolean wasSentinelTriggeredForSession) {
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.sharedPreferences, WAS_SENTINEL_COMPLETED_FOR_SESSION, wasSentinelTriggeredForSession);
    }

    public final boolean wasSentinelCompletedForSession(String sessionId) {
        boolean z2 = false;
        boolean z3 = this.sharedPreferences.getBoolean(WAS_SENTINEL_COMPLETED_FOR_SESSION, false);
        if (!z3 || Intrinsics.areEqual(sessionId, this.sharedPreferences.getString(SENTINEL_SESSION_ID, null))) {
            z2 = z3;
        } else {
            setWasSentinelCompletedForSession(false);
        }
        if (!z2) {
            storeSessionId(sessionId);
        }
        InvalidationTracker$Companion$$ExternalSyntheticOutline0.m("[SENTINEL] wasSentinelCompletedForSession: ", "SentinelSessionSpecificDataStore", null, z2);
        return z2;
    }
}
