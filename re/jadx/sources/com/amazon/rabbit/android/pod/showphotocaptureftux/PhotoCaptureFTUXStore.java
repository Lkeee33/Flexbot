package com.amazon.rabbit.android.pod.showphotocaptureftux;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoCaptureFTUXStore.kt */
/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tJ\u0016\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/pod/showphotocaptureftux/PhotoCaptureFTUXStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "stopStore", "Lcom/amazon/rabbit/android/pod/showphotocaptureftux/PhotoCaptureFTUXStopStore;", "<init>", "(Landroid/content/Context;Lcom/amazon/rabbit/android/pod/showphotocaptureftux/PhotoCaptureFTUXStopStore;)V", "preferencesName", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "canShowFTUX", "", "config", "Lcom/amazon/rabbit/android/pod/showphotocaptureftux/PhotoCaptureFTUXConfig;", "stopId", "incrementCount", "getFTUXCount", "", "Companion", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoCaptureFTUXStore implements RabbitPreferences {
    private static final int MAXIMUM = 5;
    private final String preferencesName;
    private final SharedPreferences sharedPreferences;
    private final PhotoCaptureFTUXStopStore stopStore;

    @Inject
    public PhotoCaptureFTUXStore(Context context, PhotoCaptureFTUXStopStore stopStore) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stopStore, "stopStore");
        this.stopStore = stopStore;
        this.preferencesName = "podFTUXSharedPrefFile";
        this.sharedPreferences = context.getSharedPreferences("podFTUXSharedPrefFile", 0);
    }

    private final int getFTUXCount(PhotoCaptureFTUXConfig config) {
        return this.sharedPreferences.getInt(config.getSharedPrefKey(), 0);
    }

    public final boolean canShowFTUX(PhotoCaptureFTUXConfig config, String stopId) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return this.stopStore.canShowFTUXForStop(config, stopId) && getFTUXCount(config) < 5;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    public final void incrementCount(PhotoCaptureFTUXConfig config, String stopId) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.sharedPreferences.edit().putInt(config.getSharedPrefKey(), getFTUXCount(config) + 1).apply();
        this.stopStore.recordShownForStop(config, stopId);
    }
}
