package com.amazon.rabbit.android.presentation.capturesignature;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: SignatureAssetCacheKeys.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/capturesignature/SignatureAssetCacheKeys;", "", "<init>", "()V", "getSignatureImageKey", "", "id", "getSignatureMetadataKey", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SignatureAssetCacheKeys {
    public static final int $stable = 0;
    public static final SignatureAssetCacheKeys INSTANCE = new SignatureAssetCacheKeys();

    private SignatureAssetCacheKeys() {
    }

    public final String getSignatureImageKey(String id) {
        return CursorUtil$$ExternalSyntheticOutline0.m(id, "id", "signature_", id);
    }

    public final String getSignatureMetadataKey(String id) {
        return CursorUtil$$ExternalSyntheticOutline0.m(id, "id", "signature_metadata_", id);
    }
}
