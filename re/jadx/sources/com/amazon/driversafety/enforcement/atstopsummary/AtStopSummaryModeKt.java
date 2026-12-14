package com.amazon.driversafety.enforcement.atstopsummary;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtStopSummaryMode.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isExternalEnforcementsMode", "", "Lcom/amazon/driversafety/enforcement/atstopsummary/AtStopSummaryMode;", "RabbitEnforcementAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AtStopSummaryModeKt {
    public static final boolean isExternalEnforcementsMode(AtStopSummaryMode atStopSummaryMode) {
        Intrinsics.checkNotNullParameter(atStopSummaryMode, "<this>");
        return atStopSummaryMode == AtStopSummaryMode.NETRADYNE || atStopSummaryMode == AtStopSummaryMode.ALL;
    }
}
