package com.amazon.rabbit.android.accessinformation.api.gate;

import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHoursGuardrailGate.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0006¨\u0006\u0007"}, d2 = {"isBlocking", "", "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailGate;", "accessPointName", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult;", "RabbitAndroidAccessInformationApi_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BusinessHoursGuardrailGateKt {
    public static final boolean isBlocking(BusinessHoursGuardrailGate businessHoursGuardrailGate, String accessPointName, String placeId) {
        Intrinsics.checkNotNullParameter(businessHoursGuardrailGate, "<this>");
        Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        return isBlocking(businessHoursGuardrailGate.evaluate(accessPointName, placeId));
    }

    public static final boolean isBlocking(BusinessHoursGuardrailResult businessHoursGuardrailResult) {
        Intrinsics.checkNotNullParameter(businessHoursGuardrailResult, "<this>");
        return (businessHoursGuardrailResult instanceof BusinessHoursGuardrailResult.BlockedClosedAllDay) || (businessHoursGuardrailResult instanceof BusinessHoursGuardrailResult.BlockedOutsideHours);
    }
}
