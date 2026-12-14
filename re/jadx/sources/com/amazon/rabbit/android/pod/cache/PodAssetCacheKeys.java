package com.amazon.rabbit.android.pod.cache;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: PodAssetCacheKeys.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/pod/cache/PodAssetCacheKeys;", "", "<init>", "()V", "getPODKey", "", "id", "getPODMetadataKey", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PodAssetCacheKeys {
    public static final PodAssetCacheKeys INSTANCE = new PodAssetCacheKeys();

    private PodAssetCacheKeys() {
    }

    public final String getPODKey(String id) {
        return CursorUtil$$ExternalSyntheticOutline0.m(id, "id", "pod_", id);
    }

    public final String getPODMetadataKey(String id) {
        return CursorUtil$$ExternalSyntheticOutline0.m(id, "id", "pod_metadata_", id);
    }
}
