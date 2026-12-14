package com.amazon.bivis.middleware.ble.central;

import com.amazon.bivis.middleware.ConnectivityException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: KCentralGatt.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/bivis/middleware/ble/central/KGattException;", "Lcom/amazon/bivis/middleware/ConnectivityException;", "message", "", "statusCode", "", "cause", "", "<init>", "(Ljava/lang/String;ILjava/lang/Throwable;)V", "getStatusCode", "()I", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class KGattException extends ConnectivityException {
    private final int statusCode;

    public KGattException() {
        this(null, 0, null, 7, null);
    }

    public KGattException(String str, int i2, Throwable th) {
        super(str, th);
        this.statusCode = i2;
    }

    public /* synthetic */ KGattException(String str, int i2, Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? 257 : i2, (i3 & 4) != 0 ? null : th);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }
}
