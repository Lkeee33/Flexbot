package com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchAndShowContract.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/FetchAndShowContract;", "", "requestInfo", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/RequestInfo;", "baseInfo", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/FetchAndShowInfo;", "<init>", "(Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/RequestInfo;Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/FetchAndShowInfo;)V", "getRequestInfo", "()Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/RequestInfo;", "getBaseInfo", "()Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/FetchAndShowInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchAndShowContract {
    private final FetchAndShowInfo baseInfo;
    private final RequestInfo requestInfo;

    public FetchAndShowContract(RequestInfo requestInfo, FetchAndShowInfo baseInfo) {
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        this.requestInfo = requestInfo;
        this.baseInfo = baseInfo;
    }

    public static /* synthetic */ FetchAndShowContract copy$default(FetchAndShowContract fetchAndShowContract, RequestInfo requestInfo, FetchAndShowInfo fetchAndShowInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            requestInfo = fetchAndShowContract.requestInfo;
        }
        if ((i2 & 2) != 0) {
            fetchAndShowInfo = fetchAndShowContract.baseInfo;
        }
        return fetchAndShowContract.copy(requestInfo, fetchAndShowInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RequestInfo getRequestInfo() {
        return this.requestInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FetchAndShowInfo getBaseInfo() {
        return this.baseInfo;
    }

    public final FetchAndShowContract copy(RequestInfo requestInfo, FetchAndShowInfo baseInfo) {
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        return new FetchAndShowContract(requestInfo, baseInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchAndShowContract)) {
            return false;
        }
        FetchAndShowContract fetchAndShowContract = (FetchAndShowContract) other;
        return Intrinsics.areEqual(this.requestInfo, fetchAndShowContract.requestInfo) && Intrinsics.areEqual(this.baseInfo, fetchAndShowContract.baseInfo);
    }

    public final FetchAndShowInfo getBaseInfo() {
        return this.baseInfo;
    }

    public final RequestInfo getRequestInfo() {
        return this.requestInfo;
    }

    public int hashCode() {
        return this.baseInfo.hashCode() + (this.requestInfo.hashCode() * 31);
    }

    public String toString() {
        return "FetchAndShowContract(requestInfo=" + this.requestInfo + ", baseInfo=" + this.baseInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
