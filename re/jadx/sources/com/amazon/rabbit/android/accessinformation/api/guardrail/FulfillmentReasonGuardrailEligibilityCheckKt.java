package com.amazon.rabbit.android.accessinformation.api.guardrail;

import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FulfillmentReasonGuardrailEligibilityCheck.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0003\u001a\u00020\u0004*\u00060\u0002j\u0002`\u0005\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"ELIGIBLE_REASONS", "", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "canShowAccessGuardrail", "", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentReason;", "RabbitAndroidAccessInformationApi_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FulfillmentReasonGuardrailEligibilityCheckKt {
    private static final Set<FulfillmentReason> ELIGIBLE_REASONS = SetsKt__SetsKt.setOf((Object[]) new FulfillmentReason[]{FulfillmentReason.INACCESSIBLE, FulfillmentReason.NO_SECURE_LOCATION, FulfillmentReason.BUSINESS_CLOSED, FulfillmentReason.ACCESS_CODE_ISSUE, FulfillmentReason.CUSTOMER_UNAVAILABLE});

    public static final boolean canShowAccessGuardrail(FulfillmentReason fulfillmentReason) {
        Intrinsics.checkNotNullParameter(fulfillmentReason, "<this>");
        return ELIGIBLE_REASONS.contains(fulfillmentReason);
    }
}
