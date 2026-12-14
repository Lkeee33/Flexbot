package com.amazon.statusreasonmapping;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrFulfillmentStatusReason.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\"\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bR\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/statusreasonmapping/TrFulfillmentStatusReasonMap;", "", "statusReasons", "", "Lcom/amazon/statusreasonmapping/TrFulfillmentStatusReason;", "<init>", "(Ljava/lang/Iterable;)V", "getStatusReasons$ReasonCodeMappingLibJava", "()Ljava/lang/Iterable;", "fulfillmentToTrMap", "", "", "trToFulfillmentMap", "getFulfillmentKey", "fulfillmentStatus", "fulfillmentCompletionStatus", "fulfillmentReason", "getTrKey", EnrichmentsDaoConstants.COL_SHIPPERPACKAGETROBJECTSTATE, "transportObjectReason", "getTrStatusReason", "getFulfillmentStatusReason", "ReasonCodeMappingLibJava"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrFulfillmentStatusReasonMap {
    private final Map<String, TrFulfillmentStatusReason> fulfillmentToTrMap;
    private final Iterable<TrFulfillmentStatusReason> statusReasons;
    private final Map<String, TrFulfillmentStatusReason> trToFulfillmentMap;

    public TrFulfillmentStatusReasonMap(Iterable<TrFulfillmentStatusReason> statusReasons) {
        Intrinsics.checkNotNullParameter(statusReasons, "statusReasons");
        this.statusReasons = statusReasons;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(statusReasons, 10));
        for (TrFulfillmentStatusReason trFulfillmentStatusReason : statusReasons) {
            arrayList.add(TuplesKt.to(getFulfillmentKey(trFulfillmentStatusReason.getFulfillmentStatus(), trFulfillmentStatusReason.getFulfillmentCompletionStatus(), trFulfillmentStatusReason.getFulfillmentReason()), trFulfillmentStatusReason));
        }
        this.fulfillmentToTrMap = MapsKt__MapsKt.toMap(arrayList);
        Iterable<TrFulfillmentStatusReason> iterable = this.statusReasons;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (TrFulfillmentStatusReason trFulfillmentStatusReason2 : iterable) {
            arrayList2.add(TuplesKt.to(getTrKey(trFulfillmentStatusReason2.getTransportObjectState(), trFulfillmentStatusReason2.getTransportObjectReason()), trFulfillmentStatusReason2));
        }
        this.trToFulfillmentMap = MapsKt__MapsKt.toMap(arrayList2);
    }

    private final String getFulfillmentKey(String fulfillmentStatus, String fulfillmentCompletionStatus, String fulfillmentReason) {
        if (fulfillmentCompletionStatus == null) {
            fulfillmentCompletionStatus = "";
        }
        return Exif$$ExternalSyntheticOutline0.m(fulfillmentStatus, fulfillmentCompletionStatus, fulfillmentReason);
    }

    private final String getTrKey(String transportObjectState, String transportObjectReason) {
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(transportObjectState, transportObjectReason);
    }

    public final TrFulfillmentStatusReason getFulfillmentStatusReason(String transportObjectState, String transportObjectReason) {
        Intrinsics.checkNotNullParameter(transportObjectState, "transportObjectState");
        Intrinsics.checkNotNullParameter(transportObjectReason, "transportObjectReason");
        return this.trToFulfillmentMap.get(getTrKey(transportObjectState, transportObjectReason));
    }

    public final Iterable<TrFulfillmentStatusReason> getStatusReasons$ReasonCodeMappingLibJava() {
        return this.statusReasons;
    }

    public final TrFulfillmentStatusReason getTrStatusReason(String fulfillmentStatus, String fulfillmentCompletionStatus, String fulfillmentReason) {
        Intrinsics.checkNotNullParameter(fulfillmentStatus, "fulfillmentStatus");
        Intrinsics.checkNotNullParameter(fulfillmentReason, "fulfillmentReason");
        return this.fulfillmentToTrMap.get(getFulfillmentKey(fulfillmentStatus, fulfillmentCompletionStatus, fulfillmentReason));
    }
}
