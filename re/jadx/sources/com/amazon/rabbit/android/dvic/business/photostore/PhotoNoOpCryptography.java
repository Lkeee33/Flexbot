package com.amazon.rabbit.android.dvic.business.photostore;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoNoOpCryptography.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoNoOpCryptography;", "Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoCryptography;", "<init>", "()V", "encrypt", "", "data", "decrypt", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoNoOpCryptography implements PhotoCryptography {
    public static final int $stable = 0;

    @Override // com.amazon.rabbit.android.dvic.business.photostore.PhotoCryptography
    public byte[] decrypt(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data;
    }

    @Override // com.amazon.rabbit.android.dvic.business.photostore.PhotoCryptography
    public byte[] encrypt(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data;
    }
}
