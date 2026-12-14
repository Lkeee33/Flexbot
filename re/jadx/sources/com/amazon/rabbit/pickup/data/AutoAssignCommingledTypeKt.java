package com.amazon.rabbit.pickup.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoAssignCommingledType.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, d2 = {"isStandardCommingled", "", "Lcom/amazon/rabbit/pickup/data/AutoAssignCommingledType;", "isUnifiedCommingled", "RabbitPickup-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AutoAssignCommingledTypeKt {
    public static final boolean isStandardCommingled(AutoAssignCommingledType autoAssignCommingledType) {
        Intrinsics.checkNotNullParameter(autoAssignCommingledType, "<this>");
        return autoAssignCommingledType == AutoAssignCommingledType.COMMINGLED;
    }

    public static final boolean isUnifiedCommingled(AutoAssignCommingledType autoAssignCommingledType) {
        Intrinsics.checkNotNullParameter(autoAssignCommingledType, "<this>");
        return autoAssignCommingledType == AutoAssignCommingledType.UNIFIED_COMMINGLED;
    }
}
