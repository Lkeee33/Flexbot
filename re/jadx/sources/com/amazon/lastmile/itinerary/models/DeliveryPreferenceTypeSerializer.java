package com.amazon.lastmile.itinerary.models;

import com.amazon.lastmile.mobile.serialization.SafeEnumSerializer;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Note.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/DeliveryPreferenceTypeSerializer;", "Lcom/amazon/lastmile/mobile/serialization/SafeEnumSerializer;", "Lcom/amazon/lastmile/itinerary/models/DeliveryPreferenceType;", "<init>", "()V", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliveryPreferenceTypeSerializer extends SafeEnumSerializer<DeliveryPreferenceType> {
    public static final DeliveryPreferenceTypeSerializer INSTANCE = new DeliveryPreferenceTypeSerializer();

    private DeliveryPreferenceTypeSerializer() {
        super(Reflection.getOrCreateKotlinClass(DeliveryPreferenceType.class), DeliveryPreferenceType.getEntries(), DeliveryPreferenceType.UNKNOWN);
    }
}
