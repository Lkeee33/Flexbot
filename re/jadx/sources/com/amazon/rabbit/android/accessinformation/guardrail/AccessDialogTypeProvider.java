package com.amazon.rabbit.android.accessinformation.guardrail;

import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.android.accessinformation.api.guardrail.AccessDialogType;
import com.amazon.rabbit.android.accessinformation.api.guardrail.GuardrailAccessInformation;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import kotlin.Metadata;

/* JADX INFO: compiled from: AccessDialogTypeProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/guardrail/AccessDialogTypeProvider;", "", "getGuardrailDialogType", "Lcom/amazon/rabbit/android/accessinformation/api/guardrail/AccessDialogType;", "reason", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentReason;", "accessInformation", "Lcom/amazon/rabbit/android/accessinformation/api/guardrail/GuardrailAccessInformation;", "stopId", "", "transportObjectReason", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AccessDialogTypeProvider {
    AccessDialogType getGuardrailDialogType(FulfillmentReason reason, GuardrailAccessInformation accessInformation, String stopId);

    AccessDialogType getGuardrailDialogType(TransportObjectReason transportObjectReason, GuardrailAccessInformation accessInformation, String stopId);
}
