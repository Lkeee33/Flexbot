package com.amazon.rabbit.lmp.earnings.data.gson;

import com.amazon.rabbit.lmp.earnings.gateway.models.TipEligibility;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EVGson.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/data/gson/TipEligibilityDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/TipEligibility;", "<init>", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "Companion", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TipEligibilityDeserializer implements JsonDeserializer<TipEligibility> {
    private static final String WIRE_INLINE_TIP = "INLINE_TIP";
    private static final String WIRE_SPLIT_TIP = "SPLIT_TIP";

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.JsonDeserializer
    public TipEligibility deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        String asString = null;
        if (json != null) {
            try {
                asString = json.getAsString();
            } catch (Exception unused) {
            }
        }
        if (Intrinsics.areEqual(asString, WIRE_INLINE_TIP)) {
            return TipEligibility.INLINE_TIP;
        }
        return Intrinsics.areEqual(asString, WIRE_SPLIT_TIP) ? TipEligibility.SPLIT_TIP : TipEligibility.NONE;
    }
}
