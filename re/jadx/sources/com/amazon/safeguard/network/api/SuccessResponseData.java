package com.amazon.safeguard.network.api;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NetworkResponseData.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012(\b\u0002\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR:\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/safeguard/network/api/SuccessResponseData;", "Lcom/amazon/safeguard/network/api/NetworkResponseData;", "success", "", "response", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "<init>", "(ZLjava/util/HashMap;)V", "getSuccess", "()Z", "setSuccess", "(Z)V", "getResponse", "()Ljava/util/HashMap;", "setResponse", "(Ljava/util/HashMap;)V", "network-request-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SuccessResponseData extends NetworkResponseData {
    public static final int $stable = 8;
    private HashMap<String, Object> response;
    private boolean success;

    /* JADX WARN: Multi-variable type inference failed */
    public SuccessResponseData() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public SuccessResponseData(boolean z2, HashMap<String, Object> map) {
        super(z2, map, null);
        this.success = z2;
        this.response = map;
    }

    public /* synthetic */ SuccessResponseData(boolean z2, HashMap map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z2, (i2 & 2) != 0 ? null : map);
    }

    @Override // com.amazon.safeguard.network.api.NetworkResponseData
    public HashMap<String, Object> getResponse() {
        return this.response;
    }

    @Override // com.amazon.safeguard.network.api.NetworkResponseData
    public boolean getSuccess() {
        return this.success;
    }

    @Override // com.amazon.safeguard.network.api.NetworkResponseData
    public void setResponse(HashMap<String, Object> map) {
        this.response = map;
    }

    @Override // com.amazon.safeguard.network.api.NetworkResponseData
    public void setSuccess(boolean z2) {
        this.success = z2;
    }
}
