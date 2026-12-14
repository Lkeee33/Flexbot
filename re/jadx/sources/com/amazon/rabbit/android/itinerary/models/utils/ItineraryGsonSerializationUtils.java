package com.amazon.rabbit.android.itinerary.models.utils;

import com.google.gson.Gson;
import kotlin.Metadata;

/* JADX INFO: compiled from: ItineraryGsonSerializationUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/models/utils/ItineraryGsonSerializationUtils;", "", "<init>", "()V", "dataModelGson", "Lcom/google/gson/Gson;", "getDataModelGson", "()Lcom/google/gson/Gson;", "RabbitAndroidItineraryModels_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItineraryGsonSerializationUtils {
    public static final ItineraryGsonSerializationUtils INSTANCE = new ItineraryGsonSerializationUtils();
    private static final Gson dataModelGson = new Gson();

    private ItineraryGsonSerializationUtils() {
    }

    public final Gson getDataModelGson() {
        return dataModelGson;
    }
}
