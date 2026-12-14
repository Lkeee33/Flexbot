package com.amazon.rabbit.android.accessinformation.guardrail;

import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FulfillmentReasonExtensions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003H\u0000¨\u0006\u0004"}, d2 = {"shouldShowAccessInformationDialog", "", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentReason;", "RabbitAndroidAccessInformation_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FulfillmentReasonExtensionsKt {
    public static final boolean shouldShowAccessInformationDialog(FulfillmentReason fulfillmentReason) {
        Intrinsics.checkNotNullParameter(fulfillmentReason, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new FulfillmentReason[]{FulfillmentReason.INACCESSIBLE, FulfillmentReason.NO_SECURE_LOCATION, FulfillmentReason.BUSINESS_CLOSED, FulfillmentReason.ACCESS_CODE_ISSUE}).contains(fulfillmentReason);
    }
}
