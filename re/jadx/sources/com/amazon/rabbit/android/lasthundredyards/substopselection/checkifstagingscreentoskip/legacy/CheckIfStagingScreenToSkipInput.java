package com.amazon.rabbit.android.lasthundredyards.substopselection.checkifstagingscreentoskip.legacy;

import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.data.disposition.DeliveryOption;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoadRunnerContracts.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\nHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/substopselection/checkifstagingscreentoskip/legacy/CheckIfStagingScreenToSkipInput;", "", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "substopsToAllTrs", "", "", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "autoSelectedReason", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/DeliveryOption;", "<init>", "(Lcom/amazon/rabbit/android/data/stops/model/Stop;Ljava/util/Map;Lcom/amazon/rabbit/android/onroad/core/data/disposition/DeliveryOption;)V", "getStop", "()Lcom/amazon/rabbit/android/data/stops/model/Stop;", "getSubstopsToAllTrs", "()Ljava/util/Map;", "getAutoSelectedReason", "()Lcom/amazon/rabbit/android/onroad/core/data/disposition/DeliveryOption;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckIfStagingScreenToSkipInput {
    private final DeliveryOption autoSelectedReason;
    private final Stop stop;
    private final Map<String, List<TransportRequest>> substopsToAllTrs;

    /* JADX WARN: Multi-variable type inference failed */
    public CheckIfStagingScreenToSkipInput(Stop stop, Map<String, ? extends List<TransportRequest>> substopsToAllTrs, DeliveryOption deliveryOption) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(substopsToAllTrs, "substopsToAllTrs");
        this.stop = stop;
        this.substopsToAllTrs = substopsToAllTrs;
        this.autoSelectedReason = deliveryOption;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckIfStagingScreenToSkipInput copy$default(CheckIfStagingScreenToSkipInput checkIfStagingScreenToSkipInput, Stop stop, Map map, DeliveryOption deliveryOption, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stop = checkIfStagingScreenToSkipInput.stop;
        }
        if ((i2 & 2) != 0) {
            map = checkIfStagingScreenToSkipInput.substopsToAllTrs;
        }
        if ((i2 & 4) != 0) {
            deliveryOption = checkIfStagingScreenToSkipInput.autoSelectedReason;
        }
        return checkIfStagingScreenToSkipInput.copy(stop, map, deliveryOption);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Stop getStop() {
        return this.stop;
    }

    public final Map<String, List<TransportRequest>> component2() {
        return this.substopsToAllTrs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeliveryOption getAutoSelectedReason() {
        return this.autoSelectedReason;
    }

    public final CheckIfStagingScreenToSkipInput copy(Stop stop, Map<String, ? extends List<TransportRequest>> substopsToAllTrs, DeliveryOption autoSelectedReason) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(substopsToAllTrs, "substopsToAllTrs");
        return new CheckIfStagingScreenToSkipInput(stop, substopsToAllTrs, autoSelectedReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckIfStagingScreenToSkipInput)) {
            return false;
        }
        CheckIfStagingScreenToSkipInput checkIfStagingScreenToSkipInput = (CheckIfStagingScreenToSkipInput) other;
        return Intrinsics.areEqual(this.stop, checkIfStagingScreenToSkipInput.stop) && Intrinsics.areEqual(this.substopsToAllTrs, checkIfStagingScreenToSkipInput.substopsToAllTrs) && Intrinsics.areEqual(this.autoSelectedReason, checkIfStagingScreenToSkipInput.autoSelectedReason);
    }

    public final DeliveryOption getAutoSelectedReason() {
        return this.autoSelectedReason;
    }

    public final Stop getStop() {
        return this.stop;
    }

    public final Map<String, List<TransportRequest>> getSubstopsToAllTrs() {
        return this.substopsToAllTrs;
    }

    public int hashCode() {
        int iM = DoubleList$$ExternalSyntheticOutline0.m(this.substopsToAllTrs, this.stop.hashCode() * 31, 31);
        DeliveryOption deliveryOption = this.autoSelectedReason;
        return iM + (deliveryOption == null ? 0 : deliveryOption.hashCode());
    }

    public String toString() {
        return "CheckIfStagingScreenToSkipInput(stop=" + this.stop + ", substopsToAllTrs=" + this.substopsToAllTrs + ", autoSelectedReason=" + this.autoSelectedReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
