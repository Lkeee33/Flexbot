package com.amazon.lastmile.itinerary.models;

import kotlin.Metadata;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: ItinerarySerializersModule.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/ItinerarySerializersModuleProvider;", "", "providesSerializersModule", "Lkotlinx/serialization/modules/SerializersModule;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ItinerarySerializersModuleProvider {

    /* JADX INFO: compiled from: ItinerarySerializersModule.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static SerializersModule providesSerializersModule(ItinerarySerializersModuleProvider itinerarySerializersModuleProvider) {
            return ItinerarySerializersModuleProvider.super.providesSerializersModule();
        }
    }

    default SerializersModule providesSerializersModule() {
        return ItinerarySerializersModuleKt.getItinerarySerializersModule();
    }
}
