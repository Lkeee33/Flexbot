package com.amazon.rabbit.poi.brics.detail;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiDetailInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/poi/brics/detail/PoiDetailViewState;", "", "contract", "Lcom/amazon/rabbit/poi/brics/detail/PoiDetailContract;", "<init>", "(Lcom/amazon/rabbit/poi/brics/detail/PoiDetailContract;)V", "getContract", "()Lcom/amazon/rabbit/poi/brics/detail/PoiDetailContract;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PoiDetailViewState {
    private final PoiDetailContract contract;

    public PoiDetailViewState(PoiDetailContract contract) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        this.contract = contract;
    }

    public static /* synthetic */ PoiDetailViewState copy$default(PoiDetailViewState poiDetailViewState, PoiDetailContract poiDetailContract, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            poiDetailContract = poiDetailViewState.contract;
        }
        return poiDetailViewState.copy(poiDetailContract);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PoiDetailContract getContract() {
        return this.contract;
    }

    public final PoiDetailViewState copy(PoiDetailContract contract) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        return new PoiDetailViewState(contract);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PoiDetailViewState) && Intrinsics.areEqual(this.contract, ((PoiDetailViewState) other).contract);
    }

    public final PoiDetailContract getContract() {
        return this.contract;
    }

    public int hashCode() {
        return this.contract.hashCode();
    }

    public String toString() {
        return "PoiDetailViewState(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
