package com.amazon.lastmile.mobile.weblab;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Treatment.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, d2 = {"isTreatment", "", "Lcom/amazon/lastmile/mobile/weblab/Treatment;", "(Lcom/amazon/lastmile/mobile/weblab/Treatment;)Z", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TreatmentKt {
    public static final boolean isTreatment(Treatment treatment) {
        Intrinsics.checkNotNullParameter(treatment, "<this>");
        return treatment != Treatment.C;
    }
}
