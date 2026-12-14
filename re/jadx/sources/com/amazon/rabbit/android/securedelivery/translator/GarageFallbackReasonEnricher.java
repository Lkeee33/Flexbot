package com.amazon.rabbit.android.securedelivery.translator;

import com.amazon.lastmile.itinerary.models.Fulfillment;
import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.android.itinerary.models.translator.TranslateStopResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GarageFallbackReasonEnricher.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/translator/GarageFallbackReasonEnricher;", "", "<init>", "()V", "enrichSecureDeliverySuccessOptions", "Lcom/amazon/rabbit/android/itinerary/models/translator/TranslateStopResult;", "models", "Companion", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GarageFallbackReasonEnricher {
    private static final List<FulfillmentReason> STANDARD_FALLBACK_SUCCESS_OPTIONS = CollectionsKt__CollectionsKt.listOf((Object[]) new FulfillmentReason[]{FulfillmentReason.HOUSEHOLD_MEMBER, FulfillmentReason.DOORSTEP, FulfillmentReason.REAR_DOOR, FulfillmentReason.SAFE_LOCATION, FulfillmentReason.MAILROOM});

    @Inject
    public GarageFallbackReasonEnricher() {
    }

    public final TranslateStopResult enrichSecureDeliverySuccessOptions(TranslateStopResult models) {
        Intrinsics.checkNotNullParameter(models, "models");
        List<Fulfillment> fulfillments = models.getFulfillments();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(fulfillments, 10));
        for (Fulfillment fulfillmentCopy : fulfillments) {
            if (fulfillmentCopy.getSuccessOptions().contains(FulfillmentReason.SECURE_GARAGE)) {
                fulfillmentCopy = fulfillmentCopy.copy((16375 & 1) != 0 ? fulfillmentCopy.id : null, (16375 & 2) != 0 ? fulfillmentCopy.type : null, (16375 & 4) != 0 ? fulfillmentCopy.status : null, (16375 & 8) != 0 ? fulfillmentCopy.reason : null, (16375 & 16) != 0 ? fulfillmentCopy.successOptions : CollectionsKt___CollectionsKt.distinct(CollectionsKt___CollectionsKt.plus((Collection) fulfillmentCopy.getSuccessOptions(), (Iterable) STANDARD_FALLBACK_SUCCESS_OPTIONS)), (16375 & 32) != 0 ? fulfillmentCopy.exceptionOptions : null, (16375 & 64) != 0 ? fulfillmentCopy.reattemptableOptions : null, (16375 & 128) != 0 ? fulfillmentCopy.dependencies : null, (16375 & 256) != 0 ? fulfillmentCopy.completionStatus : null, (16375 & 512) != 0 ? fulfillmentCopy.substopId : null, (16375 & 1024) != 0 ? fulfillmentCopy.stopId : null, (16375 & 2048) != 0 ? fulfillmentCopy.externalRefId : null, (16375 & 4096) != 0 ? fulfillmentCopy.clientMetaData : null, (16375 & 8192) != 0 ? fulfillmentCopy.lastUpdated : null);
            }
            arrayList.add(fulfillmentCopy);
        }
        return TranslateStopResult.copy$default(models, null, null, null, arrayList, null, null, null, 119, null);
    }
}
