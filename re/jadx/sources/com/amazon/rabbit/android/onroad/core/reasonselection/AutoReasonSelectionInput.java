package com.amazon.rabbit.android.onroad.core.reasonselection;

import a.B$$ExternalSyntheticOutline0;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.data.stops.model.Substop;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.reason.OperationAttribute;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoReasonSelectionInput.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\u001d\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\nHÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\nHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R%\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/reasonselection/AutoReasonSelectionInput;", "", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", MagicStopsDaoConstants.TABLE_SUBSTOPS, "Lcom/amazon/rabbit/android/data/stops/model/Substop;", "operationAttribute", "Lcom/amazon/rabbit/android/presentation/reason/OperationAttribute;", "trsPerSubstop", "", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/amazon/rabbit/android/presentation/reason/OperationAttribute;Ljava/util/Map;)V", "getTransportRequests", "()Ljava/util/List;", "getSubstops", "getOperationAttribute", "()Lcom/amazon/rabbit/android/presentation/reason/OperationAttribute;", "getTrsPerSubstop", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AutoReasonSelectionInput {
    private final OperationAttribute operationAttribute;
    private final List<Substop> substops;
    private final List<TransportRequest> transportRequests;
    private final Map<Substop, List<TransportRequest>> trsPerSubstop;

    /* JADX WARN: Multi-variable type inference failed */
    public AutoReasonSelectionInput(List<TransportRequest> transportRequests, List<Substop> substops, OperationAttribute operationAttribute, Map<Substop, ? extends List<TransportRequest>> map) {
        Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(operationAttribute, "operationAttribute");
        this.transportRequests = transportRequests;
        this.substops = substops;
        this.operationAttribute = operationAttribute;
        this.trsPerSubstop = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AutoReasonSelectionInput copy$default(AutoReasonSelectionInput autoReasonSelectionInput, List list, List list2, OperationAttribute operationAttribute, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = autoReasonSelectionInput.transportRequests;
        }
        if ((i2 & 2) != 0) {
            list2 = autoReasonSelectionInput.substops;
        }
        if ((i2 & 4) != 0) {
            operationAttribute = autoReasonSelectionInput.operationAttribute;
        }
        if ((i2 & 8) != 0) {
            map = autoReasonSelectionInput.trsPerSubstop;
        }
        return autoReasonSelectionInput.copy(list, list2, operationAttribute, map);
    }

    public final List<TransportRequest> component1() {
        return this.transportRequests;
    }

    public final List<Substop> component2() {
        return this.substops;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OperationAttribute getOperationAttribute() {
        return this.operationAttribute;
    }

    public final Map<Substop, List<TransportRequest>> component4() {
        return this.trsPerSubstop;
    }

    public final AutoReasonSelectionInput copy(List<TransportRequest> transportRequests, List<Substop> substops, OperationAttribute operationAttribute, Map<Substop, ? extends List<TransportRequest>> trsPerSubstop) {
        Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(operationAttribute, "operationAttribute");
        return new AutoReasonSelectionInput(transportRequests, substops, operationAttribute, trsPerSubstop);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoReasonSelectionInput)) {
            return false;
        }
        AutoReasonSelectionInput autoReasonSelectionInput = (AutoReasonSelectionInput) other;
        return Intrinsics.areEqual(this.transportRequests, autoReasonSelectionInput.transportRequests) && Intrinsics.areEqual(this.substops, autoReasonSelectionInput.substops) && this.operationAttribute == autoReasonSelectionInput.operationAttribute && Intrinsics.areEqual(this.trsPerSubstop, autoReasonSelectionInput.trsPerSubstop);
    }

    public final OperationAttribute getOperationAttribute() {
        return this.operationAttribute;
    }

    public final List<Substop> getSubstops() {
        return this.substops;
    }

    public final List<TransportRequest> getTransportRequests() {
        return this.transportRequests;
    }

    public final Map<Substop, List<TransportRequest>> getTrsPerSubstop() {
        return this.trsPerSubstop;
    }

    public int hashCode() {
        int iHashCode = (this.operationAttribute.hashCode() + B$$ExternalSyntheticOutline0.m(this.transportRequests.hashCode() * 31, 31, this.substops)) * 31;
        Map<Substop, List<TransportRequest>> map = this.trsPerSubstop;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        List<TransportRequest> list = this.transportRequests;
        List<Substop> list2 = this.substops;
        OperationAttribute operationAttribute = this.operationAttribute;
        Map<Substop, List<TransportRequest>> map = this.trsPerSubstop;
        StringBuilder sbM = CompositionImpl$$ExternalSyntheticOutline0.m("AutoReasonSelectionInput(transportRequests=", ", substops=", ", operationAttribute=", list, list2);
        sbM.append(operationAttribute);
        sbM.append(", trsPerSubstop=");
        sbM.append(map);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
