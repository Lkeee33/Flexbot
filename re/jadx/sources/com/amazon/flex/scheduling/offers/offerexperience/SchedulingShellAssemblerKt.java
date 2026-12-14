package com.amazon.flex.scheduling.offers.offerexperience;

import com.amazon.flex.scheduling.data.instantoffers.model.RealTimeAvailabilityStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingShellAssembler.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"hasInstantOffers", "", "Lcom/amazon/flex/scheduling/data/instantoffers/model/RealTimeAvailabilityStatus;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SchedulingShellAssemblerKt {
    public static final boolean hasInstantOffers(RealTimeAvailabilityStatus realTimeAvailabilityStatus) {
        Intrinsics.checkNotNullParameter(realTimeAvailabilityStatus, "<this>");
        return realTimeAvailabilityStatus.isEnabled() && realTimeAvailabilityStatus.isMapOverlayEnabled();
    }
}
