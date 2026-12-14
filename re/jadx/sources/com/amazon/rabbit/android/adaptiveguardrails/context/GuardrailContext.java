package com.amazon.rabbit.android.adaptiveguardrails.context;

import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.adaptiveguardrails.models.BusinessType;
import com.amazon.rabbit.android.adaptiveguardrails.models.Country;
import com.amazon.rabbit.android.adaptiveguardrails.models.RuleName;
import com.amazon.rabbit.android.adaptiveguardrails.models.TransporterType;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GuardrailContext.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0013H&J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H&J\u0014\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u0018H&J\b\u0010\u001e\u001a\u00020\u001aH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/context/GuardrailContext;", "", GeofenceHardblockGuardrailContext.NAME_KEY, "Lcom/amazon/rabbit/android/adaptiveguardrails/models/RuleName;", "getRuleName", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/RuleName;", "country", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/Country;", "getCountry", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/Country;", "businessType", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/BusinessType;", "getBusinessType", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/BusinessType;", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "Lcom/amazon/rabbit/android/adaptiveguardrails/models/TransporterType;", "getTransporterType", "()Lcom/amazon/rabbit/android/adaptiveguardrails/models/TransporterType;", "toJson", "Lcom/google/gson/JsonObject;", "getCacheKey", "isCacheable", "", "getAttributes", "", "Lcom/amazon/rabbitmobilemetrics/keys/EventAttributes;", "", "getMetrics", "Lcom/amazon/rabbitmobilemetrics/keys/EventMetrics;", "", "getFilteringProperties", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GuardrailContext {

    /* JADX INFO: compiled from: GuardrailContext.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getFilteringProperties(GuardrailContext guardrailContext) {
            return GuardrailContext.super.getFilteringProperties();
        }

        @Deprecated
        public static boolean isCacheable(GuardrailContext guardrailContext) {
            return GuardrailContext.super.isCacheable();
        }
    }

    Map<EventAttributes, String> getAttributes();

    BusinessType getBusinessType();

    JsonObject getCacheKey();

    Country getCountry();

    default String getFilteringProperties() {
        return "Rule: " + getRuleName() + ", Country: " + getCountry() + ", BusinessType: " + getBusinessType() + ", TransporterType: " + getTransporterType();
    }

    Map<EventMetrics, Number> getMetrics();

    RuleName getRuleName();

    TransporterType getTransporterType();

    default boolean isCacheable() {
        return true;
    }

    JsonObject toJson();
}
