package com.amazon.rabbit.android.bunny;

import java.security.PublicKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScannedKeyPolicy.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/bunny/AcceptScannedKeys;", "Lcom/amazon/rabbit/android/bunny/ScannedKeyPolicy;", "<init>", "()V", "accept", "Ljava/security/PublicKey;", "vin", "", "encodedKey", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AcceptScannedKeys implements ScannedKeyPolicy {
    @Override // com.amazon.rabbit.android.bunny.ScannedKeyPolicy
    public PublicKey accept(String vin, String encodedKey) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(encodedKey, "encodedKey");
        return KeyUtils.INSTANCE.generatePublicKey(encodedKey);
    }
}
