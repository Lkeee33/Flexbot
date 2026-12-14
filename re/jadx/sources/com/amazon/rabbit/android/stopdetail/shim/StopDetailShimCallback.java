package com.amazon.rabbit.android.stopdetail.shim;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: StopDetailShimBuilder.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/shim/StopDetailShimCallback;", "", "onError", "", "throwable", "", "getContextForMapPins", "Landroid/content/Context;", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StopDetailShimCallback {

    /* JADX INFO: compiled from: StopDetailShimBuilder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Context getContextForMapPins(StopDetailShimCallback stopDetailShimCallback) {
            return StopDetailShimCallback.super.getContextForMapPins();
        }
    }

    default Context getContextForMapPins() {
        return null;
    }

    void onError(Throwable throwable);
}
