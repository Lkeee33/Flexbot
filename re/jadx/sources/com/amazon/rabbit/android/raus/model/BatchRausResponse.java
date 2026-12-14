package com.amazon.rabbit.android.raus.model;

import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RausRequest.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\bHÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/raus/model/BatchRausResponse;", "", "responses", "", "Lcom/amazon/rabbit/android/raus/model/RausResponse;", "statusCode", "", "errorMessage", "", "<init>", "(Ljava/util/List;ILjava/lang/String;)V", "getResponses", "()Ljava/util/List;", "getStatusCode", "()I", "getErrorMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BatchRausResponse {
    private final String errorMessage;
    private final List<RausResponse> responses;
    private final int statusCode;

    public BatchRausResponse(List<RausResponse> list, int i2, String str) {
        this.responses = list;
        this.statusCode = i2;
        this.errorMessage = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BatchRausResponse copy$default(BatchRausResponse batchRausResponse, List list, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = batchRausResponse.responses;
        }
        if ((i3 & 2) != 0) {
            i2 = batchRausResponse.statusCode;
        }
        if ((i3 & 4) != 0) {
            str = batchRausResponse.errorMessage;
        }
        return batchRausResponse.copy(list, i2, str);
    }

    public final List<RausResponse> component1() {
        return this.responses;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final BatchRausResponse copy(List<RausResponse> responses, int statusCode, String errorMessage) {
        return new BatchRausResponse(responses, statusCode, errorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatchRausResponse)) {
            return false;
        }
        BatchRausResponse batchRausResponse = (BatchRausResponse) other;
        return Intrinsics.areEqual(this.responses, batchRausResponse.responses) && this.statusCode == batchRausResponse.statusCode && Intrinsics.areEqual(this.errorMessage, batchRausResponse.errorMessage);
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final List<RausResponse> getResponses() {
        return this.responses;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        List<RausResponse> list = this.responses;
        int iM = F$$ExternalSyntheticOutline0.m(this.statusCode, (list == null ? 0 : list.hashCode()) * 31, 31);
        String str = this.errorMessage;
        return iM + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        List<RausResponse> list = this.responses;
        int i2 = this.statusCode;
        String str = this.errorMessage;
        StringBuilder sb = new StringBuilder("BatchRausResponse(responses=");
        sb.append(list);
        sb.append(", statusCode=");
        sb.append(i2);
        sb.append(", errorMessage=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
