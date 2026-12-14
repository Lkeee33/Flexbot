package com.amazon.safeguard.network.api;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NetworkResponseData.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/safeguard/network/api/ErrorResponseData;", "Lcom/amazon/safeguard/network/api/NetworkResponseData;", "success", "", "errorReason", "", "<init>", "(ZLjava/lang/String;)V", "getSuccess", "()Z", "setSuccess", "(Z)V", "getErrorReason", "()Ljava/lang/String;", "setErrorReason", "(Ljava/lang/String;)V", "network-request-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrorResponseData extends NetworkResponseData {
    public static final int $stable = 8;
    private String errorReason;
    private boolean success;

    /* JADX WARN: Multi-variable type inference failed */
    public ErrorResponseData() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public ErrorResponseData(boolean z2, String str) {
        super(z2, null, str);
        this.success = z2;
        this.errorReason = str;
    }

    public /* synthetic */ ErrorResponseData(boolean z2, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? null : str);
    }

    @Override // com.amazon.safeguard.network.api.NetworkResponseData
    public String getErrorReason() {
        return this.errorReason;
    }

    @Override // com.amazon.safeguard.network.api.NetworkResponseData
    public boolean getSuccess() {
        return this.success;
    }

    @Override // com.amazon.safeguard.network.api.NetworkResponseData
    public void setErrorReason(String str) {
        this.errorReason = str;
    }

    @Override // com.amazon.safeguard.network.api.NetworkResponseData
    public void setSuccess(boolean z2) {
        this.success = z2;
    }
}
