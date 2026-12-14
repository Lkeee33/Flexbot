package com.amazon.rabbit.returns.business.util;

import com.amazon.accesspointdxcore.modules.odin.SDKMetricsConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ReturnsWorkflowType.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/returns/business/util/ReturnsWorkflowType;", "", "<init>", "(Ljava/lang/String;I)V", "ADD_RETURN_PACKAGE", SDKMetricsConstants.UPDATE_PACKAGE, "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ReturnsWorkflowType {
    ADD_RETURN_PACKAGE,
    UPDATE_PACKAGE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ReturnsWorkflowType> getEntries() {
        return $ENTRIES;
    }
}
