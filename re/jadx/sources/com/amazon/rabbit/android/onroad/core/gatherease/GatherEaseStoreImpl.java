package com.amazon.rabbit.android.onroad.core.gatherease;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.OpenSSLProvider$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: GatherEaseStoreImpl.kt */
/* JADX INFO: loaded from: classes8.dex */
@Singleton
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/gatherease/GatherEaseStoreImpl;", "Lcom/amazon/rabbit/android/onroad/core/gatherease/GatherEaseStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mSharedPreferences", "Landroid/content/SharedPreferences;", "getGatherEaseDisplayedStopId", "", "stopId", "", "setGatherEaseDisplayedStopId", "", "wasShown", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GatherEaseStoreImpl implements GatherEaseStore, RabbitPreferences {
    private static final String TAG;
    private final SharedPreferences mSharedPreferences;

    static {
        Intrinsics.checkNotNullExpressionValue("GatherEaseStoreImpl", "getSimpleName(...)");
        TAG = "GatherEaseStoreImpl";
    }

    @Inject
    public GatherEaseStoreImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(TAG, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.mSharedPreferences = sharedPreferences;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        DefaultGainProvider$$ExternalSyntheticLambda3.m(this.mSharedPreferences);
    }

    @Override // com.amazon.rabbit.android.onroad.core.gatherease.GatherEaseStore
    public boolean getGatherEaseDisplayedStopId(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        if (stopId.length() != 0) {
            return this.mSharedPreferences.getBoolean(stopId, false);
        }
        RLog.e("GatherEaseStoreImpl", "Stop ID is empty at getGatherEaseDisplayedStopId", (Throwable) null);
        return false;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    @Override // com.amazon.rabbit.android.onroad.core.gatherease.GatherEaseStore
    public void setGatherEaseDisplayedStopId(String stopId, boolean wasShown) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        if (stopId.length() == 0) {
            RLog.e("GatherEaseStoreImpl", "Stop ID is empty at setGatherEaseDisplayedStopId", (Throwable) null);
        } else {
            OpenSSLProvider$$ExternalSyntheticOutline0.m(this.mSharedPreferences, stopId, wasShown);
        }
    }
}
