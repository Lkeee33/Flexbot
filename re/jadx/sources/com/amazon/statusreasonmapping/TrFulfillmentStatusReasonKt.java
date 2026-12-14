package com.amazon.statusreasonmapping;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrFulfillmentStatusReason.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, d2 = {"toMap", "Lcom/amazon/statusreasonmapping/TrFulfillmentStatusReasonMap;", "", "Lcom/amazon/statusreasonmapping/TrFulfillmentStatusReason;", "ReasonCodeMappingLibJava"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TrFulfillmentStatusReasonKt {
    public static final TrFulfillmentStatusReasonMap toMap(List<TrFulfillmentStatusReason> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return new TrFulfillmentStatusReasonMap(list);
    }
}
