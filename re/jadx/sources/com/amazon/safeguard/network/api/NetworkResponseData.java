package com.amazon.safeguard.network.api;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: NetworkResponseData.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0017\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012&\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR:\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/amazon/safeguard/network/api/NetworkResponseData;", "", "success", "", "response", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "errorReason", "<init>", "(ZLjava/util/HashMap;Ljava/lang/String;)V", "getSuccess", "()Z", "setSuccess", "(Z)V", "getResponse", "()Ljava/util/HashMap;", "setResponse", "(Ljava/util/HashMap;)V", "getErrorReason", "()Ljava/lang/String;", "setErrorReason", "(Ljava/lang/String;)V", "network-request-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class NetworkResponseData {
    public static final int $stable = 8;
    private String errorReason;
    private HashMap<String, Object> response;
    private boolean success;

    public NetworkResponseData(boolean z2, HashMap<String, Object> map, String str) {
        this.success = z2;
        this.response = map;
        this.errorReason = str;
    }

    public String getErrorReason() {
        return this.errorReason;
    }

    public HashMap<String, Object> getResponse() {
        return this.response;
    }

    public boolean getSuccess() {
        return this.success;
    }

    public void setErrorReason(String str) {
        this.errorReason = str;
    }

    public void setResponse(HashMap<String, Object> map) {
        this.response = map;
    }

    public void setSuccess(boolean z2) {
        this.success = z2;
    }
}
