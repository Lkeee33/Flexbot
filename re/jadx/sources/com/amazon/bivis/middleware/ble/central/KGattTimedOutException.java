package com.amazon.bivis.middleware.ble.central;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KCentralGatt.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KGattTimedOutException;", "Lcom/amazon/bivis/middleware/ble/central/KGattException;", "type", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KGattTimedOutException extends KGattException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KGattTimedOutException(Class<?> type) {
        super("Operation timed out: ".concat(type.getSimpleName()), 0, null, 6, null);
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
