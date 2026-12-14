package com.amazon.location.nativeinterfaces;

import kotlin.Metadata;

/* JADX INFO: compiled from: NativeLocationProviderAdapter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0006H&J\b\u0010\r\u001a\u00020\u0006H&J\b\u0010\u000e\u001a\u00020\u0006H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/amazon/location/nativeinterfaces/NativeLocationProviderAdapter;", "", "isPrimaryLocationProvider", "", "()Z", "updateInferredLocationConfig", "", "enabled", "fetchStatus", "Lcom/amazon/location/nativeinterfaces/NativeLocationProviderFetchStatus;", "getFetchStatus-hA1Wm8k", "()I", "startLocationUpdates", "stopLocationUpdates", "checkRemoteConfig", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NativeLocationProviderAdapter {
    void checkRemoteConfig();

    /* JADX INFO: renamed from: getFetchStatus-hA1Wm8k */
    int mo12126getFetchStatushA1Wm8k();

    boolean isPrimaryLocationProvider();

    void startLocationUpdates();

    void stopLocationUpdates();

    void updateInferredLocationConfig(boolean enabled);
}
